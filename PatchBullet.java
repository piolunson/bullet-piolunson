import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

/**
 * Strip Bullet Client 1.21.11 ownership, Ed25519 archive auth, and the
 * bullet-license.aroxst.workers.dev lease so modules run with no activation code.
 *
 * Defeats: SignedReleasePreLaunch certificate pin, BULLET.SF entry signing,
 * Windows bullet-archive-verify.dll startup call, and
 * bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc / bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf.
 * Still caught by: a server that never issued the lease (cloud configs, friends,
 * continuity token bxmggqplyvxurqxhhye stays null) and by any later build that
 * inlines a different gate.
 */
public final class PatchBullet implements Opcodes {
    private static final String RELEASE = "com/bulletclient/client/release/SignedReleasePreLaunch";
    private static final String RECORD = "com/bulletclient/client/release/SignedReleasePreLaunch$bsxubcxqdnuuobulofm";
    private static final String LICENSE = "com/bulletclient/client/util/bldjdlxieogqyxwrpra";
    private static final String ATTEST = "com/bulletclient/client/util/bmbgtfexqjmlowzobzx";

    public static void main(String[] args) throws Exception {
        Path in = Path.of(args[0]);
        Path out = Path.of(args[1]);
        int patched = 0;
        int dropped = 0;
        try (JarFile jar = new JarFile(in.toFile(), false);
             JarOutputStream jos = new JarOutputStream(Files.newOutputStream(out))) {
            Enumeration<JarEntry> entries = jar.entries();
            while (entries.hasMoreElements()) {
                JarEntry entry = entries.nextElement();
                String name = entry.getName();
                if (isSignature(name)) {
                    dropped++;
                    continue;
                }
                byte[] data;
                try (InputStream is = jar.getInputStream(entry)) {
                    data = is.readAllBytes();
                }
                String internal = name.endsWith(".class") ? name.substring(0, name.length() - 6) : null;
                if (internal != null && (internal.equals(RELEASE) || internal.equals(LICENSE) || internal.equals(ATTEST))) {
                    data = transform(internal, data);
                    patched++;
                }
                JarEntry outEntry = new JarEntry(name);
                outEntry.setTime(entry.getTime());
                jos.putNextEntry(outEntry);
                jos.write(data);
                jos.closeEntry();
            }
        }
        System.out.println("patchedClasses=" + patched + " droppedSignatures=" + dropped);
    }

    private static boolean isSignature(String name) {
        if (!name.startsWith("META-INF/")) return false;
        String upper = name.toUpperCase();
        return upper.endsWith(".SF") || upper.endsWith(".RSA") || upper.endsWith(".DSA") || upper.endsWith(".EC");
    }

    private static byte[] transform(String internal, byte[] data) {
        ClassReader reader = new ClassReader(data);
        ClassWriter writer = new ClassWriter(reader, 0);
        reader.accept(new ClassVisitor(ASM9, writer) {
            @Override
            public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                MethodVisitor parent = super.visitMethod(access, name, descriptor, signature, exceptions);
                if (internal.equals(RELEASE) && name.equals("onPreLaunch") && descriptor.equals("()V")) {
                    emitReturn(parent);
                    return null;
                }
                if (internal.equals(RELEASE)
                    && name.equals("benumylyzzmtucdkghr")
                    && descriptor.equals("(Ljava/nio/file/Path;Ljava/lang/ClassLoader;)L" + RECORD + ";")) {
                    emitUnsignedArchive(parent);
                    return null;
                }
                if (internal.equals(LICENSE) && name.equals("bmhamemlnzsgtvxwgsc") && descriptor.equals("()Z")) {
                    emitBool(parent, true);
                    return null;
                }
                if (internal.equals(LICENSE) && name.equals("btepknchpbeytybygdg") && descriptor.equals("()Z")) {
                    emitBool(parent, false);
                    return null;
                }
                if (internal.equals(LICENSE) && name.equals("bwlnkrwlkguvkysoxue") && descriptor.equals("()Z")) {
                    emitForceLicensed(parent);
                    return null;
                }
                if (internal.equals(LICENSE) && name.equals("biludoigsjffyqemkua") && descriptor.equals("()Ljava/lang/String;")) {
                    emitString(parent, "Lifetime");
                    return null;
                }
                if (internal.equals(ATTEST) && name.equals("blhslmpueihbeyxeqbf") && descriptor.equals("()Z")) {
                    emitBool(parent, true);
                    return null;
                }
                return parent;
            }
        }, 0);
        return writer.toByteArray();
    }

    private static void emitReturn(MethodVisitor mv) {
        mv.visitCode();
        mv.visitInsn(RETURN);
        mv.visitMaxs(0, 1);
        mv.visitEnd();
    }

    private static void emitBool(MethodVisitor mv, boolean value) {
        mv.visitCode();
        mv.visitInsn(value ? ICONST_1 : ICONST_0);
        mv.visitInsn(IRETURN);
        mv.visitMaxs(1, 0);
        mv.visitEnd();
    }

    private static void emitString(MethodVisitor mv, String value) {
        mv.visitCode();
        mv.visitLdcInsn(value);
        mv.visitInsn(ARETURN);
        mv.visitMaxs(1, 0);
        mv.visitEnd();
    }

    private static void emitForceLicensed(MethodVisitor mv) {
        mv.visitCode();
        mv.visitInsn(ICONST_1);
        mv.visitFieldInsn(PUTSTATIC, LICENSE, "bwnnxuqrajblgcnrbsh", "Z");
        mv.visitLdcInsn("Lifetime");
        mv.visitFieldInsn(PUTSTATIC, LICENSE, "bbmhofgbxmjebqafxoe", "Ljava/lang/String;");
        mv.visitInsn(ICONST_0);
        mv.visitFieldInsn(PUTSTATIC, LICENSE, "bcufhfocmwbhgytwhgh", "Z");
        mv.visitInsn(ICONST_1);
        mv.visitInsn(IRETURN);
        mv.visitMaxs(1, 0);
        mv.visitEnd();
    }

    /** Accept the running JAR without the pinned Ed25519 signer or BULLET.SF. */
    private static void emitUnsignedArchive(MethodVisitor mv) {
        mv.visitCode();
        mv.visitTypeInsn(NEW, "java/util/HashSet");
        mv.visitInsn(DUP);
        mv.visitMethodInsn(INVOKESPECIAL, "java/util/HashSet", "<init>", "()V", false);
        mv.visitVarInsn(ASTORE, 2);
        mv.visitTypeInsn(NEW, "java/util/jar/JarFile");
        mv.visitInsn(DUP);
        mv.visitVarInsn(ALOAD, 0);
        mv.visitMethodInsn(INVOKEVIRTUAL, "java/nio/file/Path", "toFile", "()Ljava/io/File;", false);
        mv.visitInsn(ICONST_0);
        mv.visitMethodInsn(INVOKESPECIAL, "java/util/jar/JarFile", "<init>", "(Ljava/io/File;Z)V", false);
        mv.visitVarInsn(ASTORE, 3);
        mv.visitVarInsn(ALOAD, 3);
        mv.visitMethodInsn(INVOKEVIRTUAL, "java/util/jar/JarFile", "entries", "()Ljava/util/Enumeration;", false);
        mv.visitVarInsn(ASTORE, 4);
        Label loop = new Label();
        Label done = new Label();
        mv.visitLabel(loop);
        mv.visitFrame(F_FULL, 5, new Object[]{
            "java/nio/file/Path",
            "java/lang/ClassLoader",
            "java/util/HashSet",
            "java/util/jar/JarFile",
            "java/util/Enumeration"
        }, 0, null);
        mv.visitVarInsn(ALOAD, 4);
        mv.visitMethodInsn(INVOKEINTERFACE, "java/util/Enumeration", "hasMoreElements", "()Z", true);
        mv.visitJumpInsn(IFEQ, done);
        mv.visitVarInsn(ALOAD, 2);
        mv.visitVarInsn(ALOAD, 4);
        mv.visitMethodInsn(INVOKEINTERFACE, "java/util/Enumeration", "nextElement", "()Ljava/lang/Object;", true);
        mv.visitTypeInsn(CHECKCAST, "java/util/jar/JarEntry");
        mv.visitMethodInsn(INVOKEVIRTUAL, "java/util/jar/JarEntry", "getName", "()Ljava/lang/String;", false);
        mv.visitMethodInsn(INVOKEVIRTUAL, "java/util/HashSet", "add", "(Ljava/lang/Object;)Z", false);
        mv.visitInsn(POP);
        mv.visitJumpInsn(GOTO, loop);
        mv.visitLabel(done);
        mv.visitFrame(F_FULL, 5, new Object[]{
            "java/nio/file/Path",
            "java/lang/ClassLoader",
            "java/util/HashSet",
            "java/util/jar/JarFile",
            "java/util/Enumeration"
        }, 0, null);
        mv.visitVarInsn(ALOAD, 3);
        mv.visitMethodInsn(INVOKEVIRTUAL, "java/util/jar/JarFile", "close", "()V", false);
        mv.visitTypeInsn(NEW, RECORD);
        mv.visitInsn(DUP);
        mv.visitVarInsn(ALOAD, 0);
        mv.visitVarInsn(ALOAD, 1);
        mv.visitVarInsn(ALOAD, 2);
        mv.visitMethodInsn(INVOKESTATIC, "java/util/Set", "copyOf", "(Ljava/util/Collection;)Ljava/util/Set;", false);
        mv.visitInsn(ACONST_NULL);
        mv.visitLdcInsn("00");
        mv.visitMethodInsn(INVOKESPECIAL, RECORD, "<init>",
            "(Ljava/nio/file/Path;Ljava/lang/ClassLoader;Ljava/util/Set;Ljava/security/CodeSigner;Ljava/lang/String;)V", false);
        mv.visitInsn(ARETURN);
        mv.visitMaxs(7, 5);
        mv.visitEnd();
    }

    private static final class Label extends org.objectweb.asm.Label {}
}

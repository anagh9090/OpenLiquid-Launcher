package p0;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f23408a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23409b;

    /* renamed from: c, reason: collision with root package name */
    public final long f23410c;

    /* renamed from: d, reason: collision with root package name */
    public final long f23411d;

    public f(int i6, int i7, long j6, long j7) {
        this.f23408a = i6;
        this.f23409b = i7;
        this.f23410c = j6;
        this.f23411d = j7;
    }

    public static f a(File file) {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            f fVar = new f(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return fVar;
        } finally {
        }
    }

    public final void b(File file) {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f23408a);
            dataOutputStream.writeInt(this.f23409b);
            dataOutputStream.writeLong(this.f23410c);
            dataOutputStream.writeLong(this.f23411d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof f)) {
            f fVar = (f) obj;
            if (this.f23409b == fVar.f23409b && this.f23410c == fVar.f23410c && this.f23408a == fVar.f23408a && this.f23411d == fVar.f23411d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f23409b), Long.valueOf(this.f23410c), Integer.valueOf(this.f23408a), Long.valueOf(this.f23411d));
    }
}

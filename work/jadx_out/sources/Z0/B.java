package Z0;

import a1.C0154d;
import a1.C0155e;
import a1.C0156f;
import a1.InterfaceC0158h;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class B implements X0.f {

    /* renamed from: j, reason: collision with root package name */
    public static final com.google.android.gms.ads.internal.util.x f4177j = new com.google.android.gms.ads.internal.util.x(2, 50);

    /* renamed from: b, reason: collision with root package name */
    public final C0156f f4178b;

    /* renamed from: c, reason: collision with root package name */
    public final X0.f f4179c;

    /* renamed from: d, reason: collision with root package name */
    public final X0.f f4180d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f4181f;
    public final Class g;

    /* renamed from: h, reason: collision with root package name */
    public final X0.i f4182h;

    /* renamed from: i, reason: collision with root package name */
    public final X0.m f4183i;

    public B(C0156f c0156f, X0.f fVar, X0.f fVar2, int i6, int i7, X0.m mVar, Class cls, X0.i iVar) {
        this.f4178b = c0156f;
        this.f4179c = fVar;
        this.f4180d = fVar2;
        this.e = i6;
        this.f4181f = i7;
        this.f4183i = mVar;
        this.g = cls;
        this.f4182h = iVar;
    }

    @Override // X0.f
    public final void a(MessageDigest messageDigest) {
        Object f6;
        C0156f c0156f = this.f4178b;
        synchronized (c0156f) {
            C0155e c0155e = (C0155e) c0156f.f4586d;
            InterfaceC0158h interfaceC0158h = (InterfaceC0158h) ((ArrayDeque) c0155e.f811k).poll();
            if (interfaceC0158h == null) {
                interfaceC0158h = c0155e.f();
            }
            C0154d c0154d = (C0154d) interfaceC0158h;
            c0154d.f4580b = 8;
            c0154d.f4581c = byte[].class;
            f6 = c0156f.f(c0154d, byte[].class);
        }
        byte[] bArr = (byte[]) f6;
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f4181f).array();
        this.f4180d.a(messageDigest);
        this.f4179c.a(messageDigest);
        messageDigest.update(bArr);
        X0.m mVar = this.f4183i;
        if (mVar != null) {
            mVar.a(messageDigest);
        }
        this.f4182h.a(messageDigest);
        com.google.android.gms.ads.internal.util.x xVar = f4177j;
        Class cls = this.g;
        byte[] bArr2 = (byte[]) xVar.c(cls);
        if (bArr2 == null) {
            bArr2 = cls.getName().getBytes(X0.f.f4038a);
            xVar.f(cls, bArr2);
        }
        messageDigest.update(bArr2);
        this.f4178b.h(bArr);
    }

    @Override // X0.f
    public final boolean equals(Object obj) {
        if (obj instanceof B) {
            B b2 = (B) obj;
            if (this.f4181f == b2.f4181f && this.e == b2.e && s1.m.b(this.f4183i, b2.f4183i) && this.g.equals(b2.g) && this.f4179c.equals(b2.f4179c) && this.f4180d.equals(b2.f4180d) && this.f4182h.equals(b2.f4182h)) {
                return true;
            }
        }
        return false;
    }

    @Override // X0.f
    public final int hashCode() {
        int hashCode = ((((this.f4180d.hashCode() + (this.f4179c.hashCode() * 31)) * 31) + this.e) * 31) + this.f4181f;
        X0.m mVar = this.f4183i;
        if (mVar != null) {
            hashCode = (hashCode * 31) + mVar.hashCode();
        }
        return this.f4182h.f4043b.hashCode() + ((this.g.hashCode() + (hashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f4179c + ", signature=" + this.f4180d + ", width=" + this.e + ", height=" + this.f4181f + ", decodedResourceClass=" + this.g + ", transformation='" + this.f4183i + "', options=" + this.f4182h + '}';
    }
}

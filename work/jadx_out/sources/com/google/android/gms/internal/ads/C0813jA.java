package com.google.android.gms.internal.ads;

import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.gms.internal.ads.jA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0813jA implements InterfaceC1150qw {
    public static final byte[] e = {0};

    /* renamed from: a, reason: collision with root package name */
    public final Iy f12608a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12609b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f12610c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f12611d;

    public C0813jA(C1152qy c1152qy) {
        this.f12608a = new C0727hA(((C0857kA) c1152qy.f13912d.f13715l).b());
        C1239sy c1239sy = c1152qy.f13911c;
        this.f12609b = c1239sy.f14178b;
        this.f12610c = c1152qy.e.b();
        if (c1239sy.f14179c.equals(Gw.f8481D)) {
            this.f12611d = Arrays.copyOf(e, 1);
        } else {
            this.f12611d = new byte[0];
        }
    }

    public C0813jA(C1327uy c1327uy) {
        C1547zy c1547zy = c1327uy.f14915c;
        String valueOf = String.valueOf(c1547zy.f16012d);
        this.f12608a = new Mn("HMAC".concat(valueOf), new SecretKeySpec(((C0857kA) c1327uy.f14916d.f13715l).b(), "HMAC"));
        this.f12609b = c1547zy.f16010b;
        this.f12610c = c1327uy.e.b();
        if (c1547zy.f16011c.equals(C1503yy.f15681d)) {
            this.f12611d = Arrays.copyOf(e, 1);
        } else {
            this.f12611d = new byte[0];
        }
    }

    public C0813jA(Mn mn, int i6) {
        this.f12608a = mn;
        this.f12609b = i6;
        this.f12610c = new byte[0];
        this.f12611d = new byte[0];
        mn.b(i6, new byte[0]);
    }
}

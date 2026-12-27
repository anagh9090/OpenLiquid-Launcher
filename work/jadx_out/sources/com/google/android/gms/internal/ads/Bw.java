package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Bw implements InterfaceC0714gy {

    /* renamed from: b, reason: collision with root package name */
    public static final Bw f7423b = new Bw(0);

    /* renamed from: c, reason: collision with root package name */
    public static final Zx f7424c = new Zx(Jx.class, InterfaceC0756hw.class, new C1189rs(6));

    /* renamed from: d, reason: collision with root package name */
    public static final Bw f7425d = new Bw(1);
    public static final Bw e = new Bw(2);

    /* renamed from: f, reason: collision with root package name */
    public static final Zx f7426f = new Zx(Jx.class, InterfaceC1150qw.class, new C0931lx(22));

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7427a;

    public /* synthetic */ Bw(int i6) {
        this.f7427a = i6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0714gy
    public final Object a(Bt bt) {
        switch (this.f7427a) {
            case 0:
                return new Aw(bt);
            case 1:
                if (((C0670fy) bt.f7415c) != null) {
                    Iterator it = ((HashMap) bt.f7414b).values().iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((List) it.next()).iterator();
                        while (it2.hasNext()) {
                        }
                    }
                    return new Object();
                }
                throw new GeneralSecurityException("no primary in primitive set");
            default:
                Object obj = new Object();
                if (!((Lx) bt.f7416d).f9266a.isEmpty()) {
                    Px px = (Px) Qx.f9921b.f9923a.get();
                    if (px == null) {
                        px = Qx.f9922c;
                    }
                    Ct.m(bt);
                    px.getClass();
                }
                return obj;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0714gy
    public final Class b() {
        switch (this.f7427a) {
            case 0:
                return InterfaceC0756hw.class;
            case 1:
                return C1283ty.class;
            default:
                return InterfaceC1150qw.class;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0714gy
    public final Class e() {
        switch (this.f7427a) {
            case 0:
                return InterfaceC0756hw.class;
            case 1:
                return C1283ty.class;
            default:
                return InterfaceC1150qw.class;
        }
    }
}

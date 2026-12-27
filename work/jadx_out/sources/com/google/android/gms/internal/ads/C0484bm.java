package com.google.android.gms.internal.ads;

import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.bm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0484bm implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11502a;

    /* renamed from: b, reason: collision with root package name */
    public CC f11503b;

    public /* synthetic */ C0484bm() {
        this.f11502a = 3;
    }

    public static void a(C0484bm c0484bm, CC cc) {
        if (c0484bm.f11503b == null) {
            c0484bm.f11503b = cc;
            return;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f11502a) {
            case 0:
                String packageName = ((C0739hf) this.f11503b).a().getPackageName();
                Ct.C(packageName);
                return packageName;
            case 1:
                return new Io(1, (Set) this.f11503b.e());
            case 2:
                return new RunnableC1496yr((RunnableC1540zr) this.f11503b.e());
            default:
                CC cc = this.f11503b;
                if (cc != null) {
                    return cc.e();
                }
                throw new IllegalStateException();
        }
    }

    public /* synthetic */ C0484bm(CC cc, int i6) {
        this.f11502a = i6;
        this.f11503b = cc;
    }
}

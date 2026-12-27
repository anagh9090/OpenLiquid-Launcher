package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.C0240i;

/* renamed from: com.google.android.gms.internal.ads.sh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1222sh implements InterfaceC1542zt {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14121a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14122b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14123c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f14124d;

    public /* synthetic */ C1222sh(Object obj, Object obj2, Object obj3, int i6) {
        this.f14121a = i6;
        this.f14122b = obj;
        this.f14123c = obj2;
        this.f14124d = obj3;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
    public final Object a(Object obj) {
        switch (this.f14121a) {
            case 0:
                C1539zq c1539zq = (C1539zq) obj;
                C0240i c0240i = new C0240i((Context) this.f14122b);
                c0240i.f7032c = c1539zq.f15918B;
                c0240i.f7034f = c1539zq.f15919C.toString();
                c0240i.e = ((E1.a) this.f14123c).f1050k;
                c0240i.f7033d = ((Iq) this.f14124d).f8778f;
                return c0240i;
            case 1:
                C1539zq c1539zq2 = (C1539zq) this.f14123c;
                C0354Qe c0354Qe = (C0354Qe) this.f14122b;
                if (c1539zq2.f15929M) {
                    c0354Qe.K();
                }
                c0354Qe.r();
                c0354Qe.onPause();
                return ((C1352vf) this.f14124d).f0();
            case 2:
                C1539zq c1539zq3 = (C1539zq) this.f14123c;
                C0354Qe c0354Qe2 = (C0354Qe) this.f14122b;
                if (c1539zq3.f15929M) {
                    c0354Qe2.K();
                }
                c0354Qe2.r();
                c0354Qe2.onPause();
                return ((C0266Cf) this.f14124d).f0();
            default:
                C1539zq c1539zq4 = (C1539zq) this.f14123c;
                C0354Qe c0354Qe3 = (C0354Qe) this.f14122b;
                if (c1539zq4.f15929M) {
                    c0354Qe3.K();
                }
                c0354Qe3.r();
                c0354Qe3.onPause();
                return ((C0287Ff) this.f14124d).f0();
        }
    }
}

package com.google.android.gms.internal.ads;

import B1.C0035p;

/* renamed from: com.google.android.gms.internal.ads.k9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0856k9 implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12758a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0521cg f12759b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12760c;

    public /* synthetic */ C0856k9(C0521cg c0521cg, String str, int i6) {
        this.f12758a = i6;
        this.f12759b = c0521cg;
        this.f12760c = str;
    }

    @Override // com.google.android.gms.internal.ads.Gv
    public final W2.a k(Object obj) {
        String str = this.f12760c;
        C0521cg c0521cg = this.f12759b;
        switch (this.f12758a) {
            case 0:
                String str2 = (String) obj;
                C0726h9 c0726h9 = AbstractC0900l9.f12892a;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.d9)).booleanValue() && c0521cg != null && C0521cg.b(str)) {
                    return c0521cg.a(str2, C0035p.f435f.e);
                }
                return At.Q(str2);
            default:
                c0521cg.getClass();
                c0521cg.e.a(new RunnableC0434ag(c0521cg, (Throwable) obj, 1));
                return At.Q(str);
        }
    }
}

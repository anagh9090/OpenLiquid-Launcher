package B1;

import android.content.Context;
import com.google.android.gms.internal.ads.BinderC1479ya;

/* renamed from: B1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0021i extends AbstractC0033o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f412b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y0 f413c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f414d;
    public final /* synthetic */ BinderC1479ya e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0031n f415f;

    public C0021i(C0031n c0031n, Context context, Y0 y02, String str, BinderC1479ya binderC1479ya) {
        this.f412b = context;
        this.f413c = y02;
        this.f414d = str;
        this.e = binderC1479ya;
        this.f415f = c0031n;
    }

    @Override // B1.AbstractC0033o
    public final Object a() {
        C0031n.H(this.f412b, "interstitial");
        return new I();
    }

    @Override // B1.AbstractC0033o
    public final Object b(Q q5) {
        return q5.m3(new d2.b(this.f412b), this.f413c, this.f414d, this.e, 242402000);
    }

    @Override // B1.AbstractC0033o
    public final /* bridge */ /* synthetic */ Object c() {
        I0 i02 = (I0) this.f415f.f429l;
        BinderC1479ya binderC1479ya = this.e;
        return i02.l(this.f412b, this.f413c, this.f414d, binderC1479ya, 2);
    }
}

package B1;

import android.content.Context;
import com.google.android.gms.internal.ads.InterfaceC0247Aa;

/* renamed from: B1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0015f extends AbstractC0033o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f399b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y0 f400c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f401d;
    public final /* synthetic */ InterfaceC0247Aa e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0031n f402f;

    public C0015f(C0031n c0031n, Context context, Y0 y02, String str, InterfaceC0247Aa interfaceC0247Aa) {
        this.f399b = context;
        this.f400c = y02;
        this.f401d = str;
        this.e = interfaceC0247Aa;
        this.f402f = c0031n;
    }

    @Override // B1.AbstractC0033o
    public final Object a() {
        C0031n.H(this.f399b, "banner");
        return new I();
    }

    @Override // B1.AbstractC0033o
    public final Object b(Q q5) {
        return q5.i3(new d2.b(this.f399b), this.f400c, this.f401d, this.e, 242402000);
    }

    @Override // B1.AbstractC0033o
    public final /* bridge */ /* synthetic */ Object c() {
        return ((I0) this.f402f.f429l).l(this.f399b, this.f400c, this.f401d, this.e, 1);
    }
}

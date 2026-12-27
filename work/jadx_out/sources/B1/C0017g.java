package B1;

import android.content.Context;
import com.google.android.gms.internal.ads.InterfaceC0247Aa;

/* renamed from: B1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0017g extends AbstractC0033o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f405b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y0 f406c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f407d;
    public final /* synthetic */ InterfaceC0247Aa e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0031n f408f;

    public C0017g(C0031n c0031n, Context context, Y0 y02, String str, InterfaceC0247Aa interfaceC0247Aa) {
        this.f405b = context;
        this.f406c = y02;
        this.f407d = str;
        this.e = interfaceC0247Aa;
        this.f408f = c0031n;
    }

    @Override // B1.AbstractC0033o
    public final Object a() {
        C0031n.H(this.f405b, "app_open");
        return new I();
    }

    @Override // B1.AbstractC0033o
    public final Object b(Q q5) {
        return q5.B0(new d2.b(this.f405b), this.f406c, this.f407d, this.e, 242402000);
    }

    @Override // B1.AbstractC0033o
    public final /* bridge */ /* synthetic */ Object c() {
        return ((I0) this.f408f.f429l).l(this.f405b, this.f406c, this.f407d, this.e, 4);
    }
}

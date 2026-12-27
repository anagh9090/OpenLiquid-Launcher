package D1;

import B1.InterfaceC0005a;
import B1.r;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.ads.AbstractBinderC0255Bb;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.Ri;
import d2.InterfaceC1722a;

/* loaded from: classes.dex */
public final class o extends AbstractBinderC0255Bb {

    /* renamed from: l, reason: collision with root package name */
    public final AdOverlayInfoParcel f879l;

    /* renamed from: m, reason: collision with root package name */
    public final Activity f880m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f881n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f882o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f883p = false;

    public o(Activity activity, AdOverlayInfoParcel adOverlayInfoParcel) {
        this.f879l = adOverlayInfoParcel;
        this.f880m = activity;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void A() {
        j jVar = this.f879l.f6935m;
        if (jVar != null) {
            jVar.d3();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void E0(Bundle bundle) {
        j jVar;
        boolean booleanValue = ((Boolean) r.f441d.f444c.a(AbstractC1293u7.W7)).booleanValue();
        Activity activity = this.f880m;
        if (booleanValue && !this.f883p) {
            activity.requestWindowFeature(1);
        }
        boolean z5 = false;
        if (bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false)) {
            z5 = true;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f879l;
        if (adOverlayInfoParcel == null) {
            activity.finish();
            return;
        }
        if (z5) {
            activity.finish();
            return;
        }
        if (bundle == null) {
            InterfaceC0005a interfaceC0005a = adOverlayInfoParcel.f6934l;
            if (interfaceC0005a != null) {
                interfaceC0005a.y();
            }
            Ri ri = adOverlayInfoParcel.f6930E;
            if (ri != null) {
                ri.j0();
            }
            if (activity.getIntent() != null && activity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true) && (jVar = adOverlayInfoParcel.f6935m) != null) {
                jVar.f0();
            }
        }
        T1.j jVar2 = A1.r.f67A.f68a;
        c cVar = adOverlayInfoParcel.f6933k;
        if (!T1.j.u(activity, cVar, adOverlayInfoParcel.f6941s, cVar.f855s)) {
            activity.finish();
        }
    }

    public final synchronized void G3() {
        try {
            if (!this.f882o) {
                j jVar = this.f879l.f6935m;
                if (jVar != null) {
                    jVar.U2(4);
                }
                this.f882o = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void f1(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.f881n);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void n() {
        j jVar = this.f879l.f6935m;
        if (jVar != null) {
            jVar.w3();
        }
        if (this.f880m.isFinishing()) {
            G3();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void o() {
        if (this.f880m.isFinishing()) {
            G3();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void s() {
        if (this.f881n) {
            this.f880m.finish();
            return;
        }
        this.f881n = true;
        j jVar = this.f879l.f6935m;
        if (jVar != null) {
            jVar.v2();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void t() {
        if (this.f880m.isFinishing()) {
            G3();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final boolean t2() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void z() {
        this.f883p = true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void d() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void u() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void w() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void x0(InterfaceC1722a interfaceC1722a) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void L2(int i6, String[] strArr, int[] iArr) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void c2(int i6, int i7, Intent intent) {
    }
}

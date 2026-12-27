package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class Xj {

    /* renamed from: a, reason: collision with root package name */
    public final Rk f10946a;

    /* renamed from: b, reason: collision with root package name */
    public final Dk f10947b;

    /* renamed from: c, reason: collision with root package name */
    public Wj f10948c = null;

    public Xj(Rk rk, Dk dk) {
        this.f10946a = rk;
        this.f10947b = dk;
    }

    public static final int b(int i6, Context context, String str) {
        try {
            i6 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        E1.f fVar = C0035p.f435f.f436a;
        return E1.f.n(context, i6);
    }

    public final View a(FrameLayout frameLayout, WindowManager windowManager) {
        C0354Qe a6 = this.f10946a.a(B1.Y0.c(), null, null);
        a6.setVisibility(4);
        a6.setContentDescription("policy_validator");
        a6.K0("/sendMessageToSdk", new C0594e9(7, this));
        a6.K0("/hideValidatorOverlay", new Vj(this, windowManager, frameLayout));
        a6.K0("/open", new C1251t9(null, null, null, null, null));
        WeakReference weakReference = new WeakReference(a6);
        Vj vj = new Vj(this, frameLayout, windowManager);
        Dk dk = this.f10947b;
        dk.c("/loadNativeAdPolicyViolations", new Ck(dk, weakReference, "/loadNativeAdPolicyViolations", vj));
        dk.c("/showValidatorOverlay", new Ck(dk, new WeakReference(a6), "/showValidatorOverlay", new C0726h9(28)));
        return a6;
    }
}

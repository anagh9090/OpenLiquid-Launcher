package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class Vo implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final B1.Y0 f10719a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10720b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10721c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10722d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final int f10723f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final String f10724h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f10725i;

    public Vo(B1.Y0 y02, String str, boolean z5, String str2, float f6, int i6, int i7, String str3, boolean z6) {
        W1.w.f(y02, "the adSize must not be null");
        this.f10719a = y02;
        this.f10720b = str;
        this.f10721c = z5;
        this.f10722d = str2;
        this.e = f6;
        this.f10723f = i6;
        this.g = i7;
        this.f10724h = str3;
        this.f10725i = z6;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        boolean z5;
        boolean z6;
        Bundle bundle = (Bundle) obj;
        B1.Y0 y02 = this.f10719a;
        if (y02.f367o == -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.V(bundle, "smart_w", "full", z5);
        int i6 = y02.f364l;
        if (i6 == -2) {
            z6 = true;
        } else {
            z6 = false;
        }
        K.V(bundle, "smart_h", "auto", z6);
        K.Z(bundle, "ene", true, y02.f372t);
        K.V(bundle, "rafmt", "102", y02.f375w);
        K.V(bundle, "rafmt", "103", y02.f376x);
        K.V(bundle, "rafmt", "105", y02.f377y);
        K.Z(bundle, "inline_adaptive_slot", true, this.f10725i);
        K.Z(bundle, "interscroller_slot", true, y02.f377y);
        K.D("format", this.f10720b, bundle);
        K.V(bundle, "fluid", "height", this.f10721c);
        K.V(bundle, "sz", this.f10722d, !TextUtils.isEmpty(r1));
        bundle.putFloat("u_sd", this.e);
        bundle.putInt("sw", this.f10723f);
        bundle.putInt("sh", this.g);
        String str = this.f10724h;
        K.V(bundle, "sc", str, true ^ TextUtils.isEmpty(str));
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        B1.Y0[] y0Arr = y02.f369q;
        if (y0Arr == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("height", i6);
            bundle2.putInt("width", y02.f367o);
            bundle2.putBoolean("is_fluid_height", y02.f371s);
            arrayList.add(bundle2);
        } else {
            for (B1.Y0 y03 : y0Arr) {
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("is_fluid_height", y03.f371s);
                bundle3.putInt("height", y03.f364l);
                bundle3.putInt("width", y03.f367o);
                arrayList.add(bundle3);
            }
        }
        bundle.putParcelableArrayList("valid_ad_sizes", arrayList);
    }
}

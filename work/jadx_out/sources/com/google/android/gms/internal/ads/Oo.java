package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class Oo implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final Iq f9642a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9643b;

    public Oo(Iq iq, long j6) {
        this.f9642a = iq;
        this.f9643b = j6;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Bundle bundle = (Bundle) obj;
        Iq iq = this.f9642a;
        B1.V0 v02 = iq.f8777d;
        bundle.putInt("http_timeout_millis", v02.f342G);
        bundle.putString("slotname", iq.f8778f);
        int i6 = iq.f8786o.f1772l;
        if (i6 != 0) {
            int i7 = i6 - 1;
            boolean z11 = true;
            if (i7 != 1) {
                if (i7 == 2) {
                    bundle.putBoolean("is_rewarded_interstitial", true);
                }
            } else {
                bundle.putBoolean("is_new_rewarded", true);
            }
            bundle.putLong("start_signals_timestamp", this.f9643b);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);
            long j6 = v02.f347l;
            String format = simpleDateFormat.format(new Date(j6));
            if (j6 != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            K.V(bundle, "cust_age", format, z5);
            Bundle bundle2 = v02.f348m;
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            int i8 = v02.f349n;
            if (i8 != -1) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                bundle.putInt("cust_gender", i8);
            }
            List list = v02.f350o;
            if (list != null) {
                bundle.putStringArrayList("kw", new ArrayList<>(list));
            }
            int i9 = v02.f352q;
            if (i9 != -1) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z7) {
                bundle.putInt("tag_for_child_directed_treatment", i9);
            }
            if (v02.f351p) {
                bundle.putBoolean("test_request", true);
            }
            bundle.putInt("ppt_p13n", v02.f344I);
            int i10 = v02.f346k;
            if (i10 >= 2 && v02.f353r) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z8) {
                bundle.putInt("d_imp_hdr", 1);
            }
            String str = v02.f354s;
            if (i10 >= 2 && !TextUtils.isEmpty(str)) {
                z9 = true;
            } else {
                z9 = false;
            }
            K.V(bundle, "ppid", str, z9);
            Location location = v02.f356u;
            if (location != null) {
                float accuracy = location.getAccuracy() * 1000.0f;
                long time = location.getTime() * 1000;
                double latitude = location.getLatitude() * 1.0E7d;
                double longitude = 1.0E7d * location.getLongitude();
                Bundle bundle3 = new Bundle();
                bundle3.putFloat("radius", accuracy);
                bundle3.putLong("lat", (long) latitude);
                bundle3.putLong("long", (long) longitude);
                bundle3.putLong("time", time);
                bundle.putBundle("uule", bundle3);
            }
            K.D("url", v02.f357v, bundle);
            List list2 = v02.f341F;
            if (list2 != null) {
                bundle.putStringArrayList("neighboring_content_urls", new ArrayList<>(list2));
            }
            Bundle bundle4 = v02.f359x;
            if (bundle4 != null) {
                bundle.putBundle("custom_targeting", bundle4);
            }
            List list3 = v02.f360y;
            if (list3 != null) {
                bundle.putStringArrayList("category_exclusions", new ArrayList<>(list3));
            }
            K.D("request_agent", v02.f361z, bundle);
            K.D("request_pkg", v02.f336A, bundle);
            if (i10 >= 7) {
                z10 = true;
            } else {
                z10 = false;
            }
            K.Z(bundle, "is_designed_for_families", v02.f337B, z10);
            if (i10 >= 8) {
                int i11 = v02.f339D;
                if (i11 == -1) {
                    z11 = false;
                }
                if (z11) {
                    bundle.putInt("tag_for_under_age_of_consent", i11);
                }
                K.D("max_ad_content_rating", v02.f340E, bundle);
                return;
            }
            return;
        }
        throw null;
    }
}

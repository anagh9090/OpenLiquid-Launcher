package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
import q3.C2030b;
import x1.C2231a;

/* loaded from: classes.dex */
public abstract class On implements InterfaceC0615en {
    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final W2.a a(Eq eq, C1539zq c1539zq) {
        Bundle bundle;
        Bundle bundle2;
        JSONObject jSONObject = c1539zq.f15982v;
        String optString = jSONObject.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, "");
        Iq iq = (Iq) eq.f7932a.f11062l;
        Hq hq = new Hq();
        hq.f8657o.f1772l = iq.f8786o.f1772l;
        B1.V0 v02 = iq.f8777d;
        hq.f8645a = v02;
        hq.f8646b = iq.e;
        hq.f8663u = iq.f8791t;
        hq.f8647c = iq.f8778f;
        hq.f8648d = iq.f8774a;
        hq.f8649f = iq.g;
        hq.g = iq.f8779h;
        hq.f8650h = iq.f8780i;
        hq.f8651i = iq.f8781j;
        C2231a c2231a = iq.f8783l;
        hq.f8652j = c2231a;
        if (c2231a != null) {
            hq.e = c2231a.f25018k;
        }
        x1.d dVar = iq.f8784m;
        hq.f8653k = dVar;
        if (dVar != null) {
            hq.e = dVar.f25025k;
            hq.f8654l = dVar.f25026l;
        }
        hq.f8658p = iq.f8787p;
        hq.f8659q = iq.f8788q;
        hq.f8660r = iq.f8776c;
        hq.f8661s = iq.f8789r;
        hq.f8662t = iq.f8790s;
        hq.f8647c = optString;
        Bundle bundle3 = v02.f358w;
        if (bundle3 == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(bundle3);
        }
        Bundle bundle4 = bundle.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle4 == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = new Bundle(bundle4);
        }
        bundle2.putInt("gw", 1);
        String optString2 = jSONObject.optString("mad_hac", null);
        if (optString2 != null) {
            bundle2.putString("mad_hac", optString2);
        }
        String optString3 = jSONObject.optString("adJson", null);
        if (optString3 != null) {
            bundle2.putString("_ad", optString3);
        }
        bundle2.putBoolean("_noRefresh", true);
        JSONObject jSONObject2 = c1539zq.f15920D;
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String optString4 = jSONObject2.optString(next, null);
            if (next != null) {
                bundle2.putString(next, optString4);
            }
        }
        bundle.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle2);
        hq.f8645a = new B1.V0(v02.f346k, v02.f347l, bundle2, v02.f349n, v02.f350o, v02.f351p, v02.f352q, v02.f353r, v02.f354s, v02.f355t, v02.f356u, v02.f357v, bundle, v02.f359x, v02.f360y, v02.f361z, v02.f336A, v02.f337B, v02.f338C, v02.f339D, v02.f340E, v02.f341F, v02.f342G, v02.f343H, v02.f344I, v02.f345J);
        Iq a6 = hq.a();
        Bundle bundle5 = new Bundle();
        C2030b c2030b = eq.f7933b;
        Bundle bundle6 = new Bundle();
        Bq bq = (Bq) c2030b.f23488l;
        bundle6.putStringArrayList("nofill_urls", new ArrayList<>(bq.f7397a));
        bundle6.putInt("refresh_interval", bq.f7399c);
        bundle6.putString("gws_query_id", bq.f7398b);
        bundle5.putBundle("parent_common_config", bundle6);
        Iq iq2 = (Iq) eq.f7932a.f11062l;
        Bundle bundle7 = new Bundle();
        bundle7.putString("initial_ad_unit_id", iq2.f8778f);
        bundle7.putString("allocation_id", c1539zq.f15984w);
        bundle7.putString("ad_source_name", c1539zq.f15922F);
        bundle7.putStringArrayList("click_urls", new ArrayList<>(c1539zq.f15947c));
        bundle7.putStringArrayList("imp_urls", new ArrayList<>(c1539zq.f15949d));
        bundle7.putStringArrayList("manual_tracking_urls", new ArrayList<>(c1539zq.f15970p));
        bundle7.putStringArrayList("fill_urls", new ArrayList<>(c1539zq.f15964m));
        bundle7.putStringArrayList("video_start_urls", new ArrayList<>(c1539zq.g));
        bundle7.putStringArrayList("video_reward_urls", new ArrayList<>(c1539zq.f15954h));
        bundle7.putStringArrayList("video_complete_urls", new ArrayList<>(c1539zq.f15956i));
        bundle7.putString("transaction_id", c1539zq.f15958j);
        bundle7.putString("valid_from_timestamp", c1539zq.f15960k);
        bundle7.putBoolean("is_closable_area_disabled", c1539zq.f15932P);
        bundle7.putString("recursive_server_response_data", c1539zq.f15969o0);
        C1481yc c1481yc = c1539zq.f15962l;
        if (c1481yc != null) {
            Bundle bundle8 = new Bundle();
            bundle8.putInt("rb_amount", c1481yc.f15539l);
            bundle8.putString("rb_type", c1481yc.f15538k);
            bundle7.putParcelableArray("rewards", new Bundle[]{bundle8});
        }
        bundle5.putBundle("parent_ad_config", bundle7);
        return c(a6, bundle5, c1539zq, eq);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final boolean b(Eq eq, C1539zq c1539zq) {
        if (!TextUtils.isEmpty(c1539zq.f15982v.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, ""))) {
            return true;
        }
        return false;
    }

    public abstract C0925lr c(Iq iq, Bundle bundle, C1539zq c1539zq, Eq eq);
}

package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ep, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0617ep implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12054a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12055b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f12056c;

    public /* synthetic */ C0617ep(int i6, Object obj, Object obj2) {
        this.f12054a = i6;
        this.f12055b = obj;
        this.f12056c = obj2;
    }

    private final void b(Object obj) {
        String str;
        int i6;
        int i7;
        String str2;
        JSONArray optJSONArray;
        String str3;
        Uo uo = (Uo) this.f12055b;
        ArrayList<String> arrayList = (ArrayList) this.f12056c;
        Bundle bundle = (Bundle) obj;
        uo.getClass();
        bundle.putInt("native_version", 3);
        bundle.putStringArrayList("native_templates", arrayList);
        bundle.putStringArrayList("native_custom_templates", ((Iq) uo.f10470c).f8779h);
        if (((Iq) uo.f10470c).f8780i.f13772k > 3) {
            bundle.putBoolean("enable_native_media_orientation", true);
            int i8 = ((Iq) uo.f10470c).f8780i.f13779r;
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 != 4) {
                            str3 = "unknown";
                        } else {
                            str3 = "square";
                        }
                    } else {
                        str3 = "portrait";
                    }
                } else {
                    str3 = "landscape";
                }
            } else {
                str3 = "any";
            }
            if (!"unknown".equals(str3)) {
                bundle.putString("native_media_orientation", str3);
            }
        }
        int i9 = ((Iq) uo.f10470c).f8780i.f13774m;
        if (i9 != 0) {
            if (i9 != 1) {
                if (i9 != 2) {
                    str = "unknown";
                } else {
                    str = "landscape";
                }
            } else {
                str = "portrait";
            }
        } else {
            str = "any";
        }
        if (!"unknown".equals(str)) {
            bundle.putString("native_image_orientation", str);
        }
        bundle.putBoolean("native_multiple_images", ((Iq) uo.f10470c).f8780i.f13775n);
        bundle.putBoolean("use_custom_mute", ((Iq) uo.f10470c).f8780i.f13778q);
        C1119q8 c1119q8 = ((Iq) uo.f10470c).f8780i;
        if (c1119q8.f13780s != 0) {
            bundle.putBoolean("sccg_tap", c1119q8.f13781t);
            bundle.putInt("sccg_dir", ((Iq) uo.f10470c).f8780i.f13780s);
        }
        PackageInfo packageInfo = (PackageInfo) uo.f10471d;
        if (packageInfo == null) {
            i6 = 0;
        } else {
            i6 = packageInfo.versionCode;
        }
        com.google.android.gms.ads.internal.util.H h6 = (com.google.android.gms.ads.internal.util.H) uo.e;
        h6.s();
        synchronized (h6.f6970a) {
            i7 = h6.f6985r;
        }
        if (i6 > i7) {
            ((com.google.android.gms.ads.internal.util.H) uo.e).G();
            ((com.google.android.gms.ads.internal.util.H) uo.e).H(i6);
        }
        JSONObject E5 = ((com.google.android.gms.ads.internal.util.H) uo.e).E();
        String str4 = null;
        if (E5 != null && (optJSONArray = E5.optJSONArray(((Iq) uo.f10470c).f8778f)) != null) {
            str4 = optJSONArray.toString();
        }
        if (!TextUtils.isEmpty(str4)) {
            bundle.putString("native_advanced_settings", str4);
        }
        int i10 = ((Iq) uo.f10470c).f8782k;
        if (i10 > 1) {
            bundle.putInt("max_num_ads", i10);
        }
        L9 l9 = ((Iq) uo.f10470c).f8775b;
        if (l9 != null) {
            if (TextUtils.isEmpty(l9.f9150m)) {
                if (l9.f9148k >= 2) {
                    int i11 = l9.f9151n;
                    if (i11 != 2) {
                        if (i11 != 3) {
                            str2 = "l";
                        } else {
                            str2 = "p";
                        }
                    } else {
                        str2 = "l";
                    }
                } else {
                    int i12 = l9.f9149l;
                    if (i12 != 1) {
                        if (i12 != 2) {
                            E1.k.e("Instream ad video aspect ratio " + i12 + " is wrong.");
                        } else {
                            str2 = "p";
                        }
                    }
                    str2 = "l";
                }
                bundle.putString("ia_var", str2);
            } else {
                bundle.putString("ad_tag", l9.f9150m);
            }
            bundle.putBoolean("instr", true);
        }
        if (((Iq) uo.f10470c).a() != null) {
            bundle.putBoolean("has_delayed_banner_listener", true);
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Pa)).booleanValue()) {
            if (((Iq) uo.f10470c).f8780i.f13777p != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("startMuted", ((Iq) uo.f10470c).f8780i.f13777p.f330k);
                bundle2.putBoolean("clickToExpandRequested", ((Iq) uo.f10470c).f8780i.f13777p.f332m);
                bundle2.putBoolean("customControlsRequested", ((Iq) uo.f10470c).f8780i.f13777p.f331l);
                bundle.putBundle("video", bundle2);
            }
            bundle.putBoolean("disable_image_loading", ((Iq) uo.f10470c).f8780i.f13773l);
            bundle.putInt("preferred_ad_choices_position", ((Iq) uo.f10470c).f8780i.f13776o);
        }
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        long longValue;
        int intValue;
        switch (this.f12054a) {
            case 0:
                C0661fp c0661fp = (C0661fp) this.f12055b;
                Bundle bundle = (Bundle) this.f12056c;
                Bundle bundle2 = (Bundle) obj;
                C1161r7 c1161r7 = AbstractC1293u7.f14544X4;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    bundle2.putBundle("quality_signals", bundle);
                } else {
                    if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14538W4)).booleanValue()) {
                        synchronized (C0661fp.f12174k) {
                            c0661fp.e.e(c0661fp.g.f8777d);
                            bundle2.putBundle("quality_signals", c0661fp.f12179f.a());
                        }
                    } else {
                        c0661fp.e.e(c0661fp.g.f8777d);
                        bundle2.putBundle("quality_signals", c0661fp.f12179f.a());
                    }
                }
                bundle2.putString("seq_num", c0661fp.f12176b);
                if (!c0661fp.f12180h.r()) {
                    bundle2.putString("session_id", c0661fp.f12177c);
                }
                bundle2.putBoolean("client_purpose_one", !c0661fp.f12180h.r());
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14550Y4)).booleanValue()) {
                    try {
                        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                        bundle2.putString("_app_id", com.google.android.gms.ads.internal.util.J.E(c0661fp.f12175a));
                    } catch (RemoteException | RuntimeException e) {
                        A1.r.f67A.g.i("AppStatsSignal_AppId", e);
                    }
                }
                C1161r7 c1161r72 = AbstractC1293u7.f14556Z4;
                B1.r rVar2 = B1.r.f441d;
                if (((Boolean) rVar2.f444c.a(c1161r72)).booleanValue() && c0661fp.g.f8778f != null) {
                    Bundle bundle3 = new Bundle();
                    Long l2 = (Long) c0661fp.f12182j.f13143d.get(c0661fp.g.f8778f);
                    if (l2 == null) {
                        longValue = -1;
                    } else {
                        longValue = l2.longValue();
                    }
                    bundle3.putLong("dload", longValue);
                    Integer num = (Integer) c0661fp.f12182j.f13141b.get(c0661fp.g.f8778f);
                    if (num == null) {
                        intValue = 0;
                    } else {
                        intValue = num.intValue();
                    }
                    bundle3.putInt("pcc", intValue);
                    bundle2.putBundle("ad_unit_quality_signals", bundle3);
                }
                if (((Boolean) rVar2.f444c.a(AbstractC1293u7.O8)).booleanValue()) {
                    A1.r rVar3 = A1.r.f67A;
                    if (rVar3.g.f15162k.get() > 0) {
                        bundle2.putInt("nrwv", rVar3.g.f15162k.get());
                        return;
                    }
                    return;
                }
                return;
            case 1:
                Bundle bundle4 = (Bundle) obj;
                JSONObject jSONObject = (JSONObject) this.f12055b;
                if (jSONObject != null) {
                    bundle4.putString("fwd_cld", jSONObject.toString());
                }
                JSONObject jSONObject2 = (JSONObject) this.f12056c;
                if (jSONObject2 != null) {
                    bundle4.putString("fwd_common_cld", jSONObject2.toString());
                    return;
                }
                return;
            case 2:
                b(obj);
                return;
            default:
                Bundle bundle5 = (Bundle) obj;
                bundle5.putString("rtb", (String) this.f12055b);
                Bundle bundle6 = (Bundle) this.f12056c;
                if (!bundle6.isEmpty()) {
                    bundle5.putBundle("adapter_initialization_status", bundle6);
                    return;
                }
                return;
        }
    }
}

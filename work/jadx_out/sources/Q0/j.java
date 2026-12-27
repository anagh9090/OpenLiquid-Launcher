package Q0;

import A1.r;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.AbstractC0996na;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.C0339Ob;
import com.google.android.gms.internal.ads.C0494bw;
import com.google.android.gms.internal.ads.C0515ca;
import com.google.android.gms.internal.ads.C0788il;
import com.google.android.gms.internal.ads.C1040oa;
import com.google.android.gms.internal.ads.C1215sa;
import com.google.android.gms.internal.ads.C1308uf;
import com.google.android.gms.internal.ads.C1381w7;
import com.google.android.gms.internal.ads.C1469y7;
import com.google.android.gms.internal.ads.C1500yv;
import com.google.android.gms.internal.ads.C1539zq;
import com.google.android.gms.internal.ads.D9;
import com.google.android.gms.internal.ads.Eq;
import com.google.android.gms.internal.ads.InterfaceC0615en;
import com.google.android.gms.internal.ads.InterfaceC1320ur;
import com.google.android.gms.internal.ads.K;
import com.google.android.gms.internal.ads.L;
import com.google.android.gms.internal.ads.Ln;
import com.google.android.gms.internal.ads.Mq;
import com.google.android.gms.internal.ads.Mr;
import com.google.android.gms.internal.ads.RunnableC1496yr;
import com.google.android.gms.internal.ads.Rv;
import com.google.android.gms.internal.ads.Tn;
import com.google.android.gms.internal.ads.Tv;
import com.google.android.gms.internal.ads.Ug;
import com.google.android.gms.internal.ads.Wv;
import com.google.android.gms.internal.ads.Xl;
import com.google.android.gms.internal.ads.Xn;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s0.n;
import x0.C2230j;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public Object f2692a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2693b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2694c;

    /* renamed from: d, reason: collision with root package name */
    public Object f2695d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f2696f;
    public Object g;

    /* renamed from: h, reason: collision with root package name */
    public Object f2697h;

    /* renamed from: i, reason: collision with root package name */
    public Object f2698i;

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        this.f2692a = obj;
        this.f2693b = obj2;
        this.f2694c = obj3;
        this.f2695d = obj4;
        this.e = obj5;
        this.f2696f = obj6;
        this.g = obj7;
        this.f2697h = obj8;
        this.f2698i = obj9;
    }

    public static final String q(String str) {
        try {
            return new JSONObject(str).optString("request_id", "");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String s(String str, String str2, String str3, C0788il c0788il) {
        Boolean bool;
        String str4;
        if (!TextUtils.isEmpty(str3)) {
            if (new JSONObject(str3).optString("is_gbid").equals("true")) {
                bool = Boolean.TRUE;
                if (bool.booleanValue()) {
                    int lastIndexOf = str.lastIndexOf("&");
                    String str5 = null;
                    if (lastIndexOf != -1) {
                        str4 = str.substring(0, lastIndexOf);
                    } else {
                        str4 = null;
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        try {
                            byte[] decode = Base64.decode(str4, 11);
                            byte[] bytes = str2.getBytes("UTF-8");
                            try {
                                str5 = new JSONObject(str3).getString("arek");
                            } catch (JSONException e) {
                                E.k("Failed to get key from QueryJSONMap".concat(e.toString()));
                                r.f67A.g.i("CryptoUtils.getKeyFromQueryJsonMap", e);
                            }
                            return Mq.a(decode, bytes, str5, c0788il);
                        } catch (UnsupportedEncodingException e4) {
                            E.k("Failed to decode the adResponse. ".concat(e4.toString()));
                            r.f67A.g.i("PreloadedLoader.decryptAdResponseIfNecessary", e4);
                        }
                    }
                }
            }
            bool = Boolean.FALSE;
            if (bool.booleanValue()) {
            }
        }
        return str;
    }

    public ArrayList a() {
        n nVar;
        int G4;
        int G5;
        int G6;
        int G7;
        int G8;
        int G9;
        int G10;
        int G11;
        int G12;
        int G13;
        int G14;
        int G15;
        int G16;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        n g = n.g(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?");
        g.o(1, 200);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2692a;
        workDatabase_Impl.b();
        Cursor l2 = workDatabase_Impl.l(g);
        try {
            G4 = com.bumptech.glide.e.G(l2, "required_network_type");
            G5 = com.bumptech.glide.e.G(l2, "requires_charging");
            G6 = com.bumptech.glide.e.G(l2, "requires_device_idle");
            G7 = com.bumptech.glide.e.G(l2, "requires_battery_not_low");
            G8 = com.bumptech.glide.e.G(l2, "requires_storage_not_low");
            G9 = com.bumptech.glide.e.G(l2, "trigger_content_update_delay");
            G10 = com.bumptech.glide.e.G(l2, "trigger_max_content_delay");
            G11 = com.bumptech.glide.e.G(l2, "content_uri_triggers");
            G12 = com.bumptech.glide.e.G(l2, "id");
            G13 = com.bumptech.glide.e.G(l2, "state");
            G14 = com.bumptech.glide.e.G(l2, "worker_class_name");
            G15 = com.bumptech.glide.e.G(l2, "input_merger_class_name");
            G16 = com.bumptech.glide.e.G(l2, "input");
            nVar = g;
        } catch (Throwable th) {
            th = th;
            nVar = g;
        }
        try {
            int G17 = com.bumptech.glide.e.G(l2, "output");
            int G18 = com.bumptech.glide.e.G(l2, "initial_delay");
            int G19 = com.bumptech.glide.e.G(l2, "interval_duration");
            int G20 = com.bumptech.glide.e.G(l2, "flex_duration");
            int G21 = com.bumptech.glide.e.G(l2, "run_attempt_count");
            int G22 = com.bumptech.glide.e.G(l2, "backoff_policy");
            int G23 = com.bumptech.glide.e.G(l2, "backoff_delay_duration");
            int G24 = com.bumptech.glide.e.G(l2, "period_start_time");
            int G25 = com.bumptech.glide.e.G(l2, "minimum_retention_duration");
            int G26 = com.bumptech.glide.e.G(l2, "schedule_requested_at");
            int G27 = com.bumptech.glide.e.G(l2, "run_in_foreground");
            int G28 = com.bumptech.glide.e.G(l2, "out_of_quota_policy");
            int i6 = G17;
            ArrayList arrayList = new ArrayList(l2.getCount());
            while (l2.moveToNext()) {
                String string = l2.getString(G12);
                int i7 = G12;
                String string2 = l2.getString(G14);
                int i8 = G14;
                J0.c cVar = new J0.c();
                int i9 = G4;
                cVar.f1752a = com.bumptech.glide.d.A(l2.getInt(G4));
                if (l2.getInt(G5) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                cVar.f1753b = z5;
                if (l2.getInt(G6) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                cVar.f1754c = z6;
                if (l2.getInt(G7) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                cVar.f1755d = z7;
                if (l2.getInt(G8) != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                cVar.e = z8;
                int i10 = G5;
                int i11 = G6;
                cVar.f1756f = l2.getLong(G9);
                cVar.g = l2.getLong(G10);
                cVar.f1757h = com.bumptech.glide.d.e(l2.getBlob(G11));
                i iVar = new i(string, string2);
                iVar.f2677b = com.bumptech.glide.d.C(l2.getInt(G13));
                iVar.f2679d = l2.getString(G15);
                iVar.e = J0.g.a(l2.getBlob(G16));
                int i12 = i6;
                iVar.f2680f = J0.g.a(l2.getBlob(i12));
                int i13 = G16;
                int i14 = G18;
                iVar.g = l2.getLong(i14);
                i6 = i12;
                int i15 = G19;
                iVar.f2681h = l2.getLong(i15);
                int i16 = G7;
                int i17 = G20;
                iVar.f2682i = l2.getLong(i17);
                int i18 = G21;
                iVar.f2684k = l2.getInt(i18);
                int i19 = G22;
                iVar.f2685l = com.bumptech.glide.d.z(l2.getInt(i19));
                G20 = i17;
                int i20 = G23;
                iVar.f2686m = l2.getLong(i20);
                int i21 = G24;
                iVar.f2687n = l2.getLong(i21);
                G24 = i21;
                int i22 = G25;
                iVar.f2688o = l2.getLong(i22);
                int i23 = G26;
                iVar.f2689p = l2.getLong(i23);
                int i24 = G27;
                if (l2.getInt(i24) != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                iVar.f2690q = z9;
                int i25 = G28;
                iVar.f2691r = com.bumptech.glide.d.B(l2.getInt(i25));
                iVar.f2683j = cVar;
                arrayList.add(iVar);
                G23 = i20;
                G7 = i16;
                G22 = i19;
                G28 = i25;
                G5 = i10;
                G18 = i14;
                G19 = i15;
                G21 = i18;
                G26 = i23;
                G14 = i8;
                G4 = i9;
                G27 = i24;
                G25 = i22;
                G16 = i13;
                G12 = i7;
                G6 = i11;
            }
            l2.close();
            nVar.j();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            l2.close();
            nVar.j();
            throw th;
        }
    }

    public ArrayList b(int i6) {
        n nVar;
        int G4;
        int G5;
        int G6;
        int G7;
        int G8;
        int G9;
        int G10;
        int G11;
        int G12;
        int G13;
        int G14;
        int G15;
        int G16;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        n g = n.g(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))");
        g.o(1, i6);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2692a;
        workDatabase_Impl.b();
        Cursor l2 = workDatabase_Impl.l(g);
        try {
            G4 = com.bumptech.glide.e.G(l2, "required_network_type");
            G5 = com.bumptech.glide.e.G(l2, "requires_charging");
            G6 = com.bumptech.glide.e.G(l2, "requires_device_idle");
            G7 = com.bumptech.glide.e.G(l2, "requires_battery_not_low");
            G8 = com.bumptech.glide.e.G(l2, "requires_storage_not_low");
            G9 = com.bumptech.glide.e.G(l2, "trigger_content_update_delay");
            G10 = com.bumptech.glide.e.G(l2, "trigger_max_content_delay");
            G11 = com.bumptech.glide.e.G(l2, "content_uri_triggers");
            G12 = com.bumptech.glide.e.G(l2, "id");
            G13 = com.bumptech.glide.e.G(l2, "state");
            G14 = com.bumptech.glide.e.G(l2, "worker_class_name");
            G15 = com.bumptech.glide.e.G(l2, "input_merger_class_name");
            G16 = com.bumptech.glide.e.G(l2, "input");
            nVar = g;
        } catch (Throwable th) {
            th = th;
            nVar = g;
        }
        try {
            int G17 = com.bumptech.glide.e.G(l2, "output");
            int G18 = com.bumptech.glide.e.G(l2, "initial_delay");
            int G19 = com.bumptech.glide.e.G(l2, "interval_duration");
            int G20 = com.bumptech.glide.e.G(l2, "flex_duration");
            int G21 = com.bumptech.glide.e.G(l2, "run_attempt_count");
            int G22 = com.bumptech.glide.e.G(l2, "backoff_policy");
            int G23 = com.bumptech.glide.e.G(l2, "backoff_delay_duration");
            int G24 = com.bumptech.glide.e.G(l2, "period_start_time");
            int G25 = com.bumptech.glide.e.G(l2, "minimum_retention_duration");
            int G26 = com.bumptech.glide.e.G(l2, "schedule_requested_at");
            int G27 = com.bumptech.glide.e.G(l2, "run_in_foreground");
            int G28 = com.bumptech.glide.e.G(l2, "out_of_quota_policy");
            int i7 = G17;
            ArrayList arrayList = new ArrayList(l2.getCount());
            while (l2.moveToNext()) {
                String string = l2.getString(G12);
                int i8 = G12;
                String string2 = l2.getString(G14);
                int i9 = G14;
                J0.c cVar = new J0.c();
                int i10 = G4;
                cVar.f1752a = com.bumptech.glide.d.A(l2.getInt(G4));
                if (l2.getInt(G5) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                cVar.f1753b = z5;
                if (l2.getInt(G6) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                cVar.f1754c = z6;
                if (l2.getInt(G7) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                cVar.f1755d = z7;
                if (l2.getInt(G8) != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                cVar.e = z8;
                int i11 = G5;
                int i12 = G6;
                cVar.f1756f = l2.getLong(G9);
                cVar.g = l2.getLong(G10);
                cVar.f1757h = com.bumptech.glide.d.e(l2.getBlob(G11));
                i iVar = new i(string, string2);
                iVar.f2677b = com.bumptech.glide.d.C(l2.getInt(G13));
                iVar.f2679d = l2.getString(G15);
                iVar.e = J0.g.a(l2.getBlob(G16));
                int i13 = i7;
                iVar.f2680f = J0.g.a(l2.getBlob(i13));
                int i14 = G18;
                int i15 = G16;
                iVar.g = l2.getLong(i14);
                i7 = i13;
                int i16 = G19;
                iVar.f2681h = l2.getLong(i16);
                int i17 = G7;
                int i18 = G20;
                iVar.f2682i = l2.getLong(i18);
                int i19 = G21;
                iVar.f2684k = l2.getInt(i19);
                int i20 = G22;
                iVar.f2685l = com.bumptech.glide.d.z(l2.getInt(i20));
                G20 = i18;
                int i21 = G23;
                iVar.f2686m = l2.getLong(i21);
                int i22 = G24;
                iVar.f2687n = l2.getLong(i22);
                G24 = i22;
                int i23 = G25;
                iVar.f2688o = l2.getLong(i23);
                int i24 = G26;
                iVar.f2689p = l2.getLong(i24);
                int i25 = G27;
                if (l2.getInt(i25) != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                iVar.f2690q = z9;
                int i26 = G28;
                iVar.f2691r = com.bumptech.glide.d.B(l2.getInt(i26));
                iVar.f2683j = cVar;
                arrayList.add(iVar);
                G23 = i21;
                G7 = i17;
                G22 = i20;
                G28 = i26;
                G5 = i11;
                G26 = i24;
                G12 = i8;
                G14 = i9;
                G4 = i10;
                G27 = i25;
                G16 = i15;
                G18 = i14;
                G19 = i16;
                G21 = i19;
                G25 = i23;
                G6 = i12;
            }
            l2.close();
            nVar.j();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            l2.close();
            nVar.j();
            throw th;
        }
    }

    public ArrayList c() {
        n nVar;
        int G4;
        int G5;
        int G6;
        int G7;
        int G8;
        int G9;
        int G10;
        int G11;
        int G12;
        int G13;
        int G14;
        int G15;
        int G16;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        n g = n.g(0, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2692a;
        workDatabase_Impl.b();
        Cursor l2 = workDatabase_Impl.l(g);
        try {
            G4 = com.bumptech.glide.e.G(l2, "required_network_type");
            G5 = com.bumptech.glide.e.G(l2, "requires_charging");
            G6 = com.bumptech.glide.e.G(l2, "requires_device_idle");
            G7 = com.bumptech.glide.e.G(l2, "requires_battery_not_low");
            G8 = com.bumptech.glide.e.G(l2, "requires_storage_not_low");
            G9 = com.bumptech.glide.e.G(l2, "trigger_content_update_delay");
            G10 = com.bumptech.glide.e.G(l2, "trigger_max_content_delay");
            G11 = com.bumptech.glide.e.G(l2, "content_uri_triggers");
            G12 = com.bumptech.glide.e.G(l2, "id");
            G13 = com.bumptech.glide.e.G(l2, "state");
            G14 = com.bumptech.glide.e.G(l2, "worker_class_name");
            G15 = com.bumptech.glide.e.G(l2, "input_merger_class_name");
            G16 = com.bumptech.glide.e.G(l2, "input");
            nVar = g;
        } catch (Throwable th) {
            th = th;
            nVar = g;
        }
        try {
            int G17 = com.bumptech.glide.e.G(l2, "output");
            int G18 = com.bumptech.glide.e.G(l2, "initial_delay");
            int G19 = com.bumptech.glide.e.G(l2, "interval_duration");
            int G20 = com.bumptech.glide.e.G(l2, "flex_duration");
            int G21 = com.bumptech.glide.e.G(l2, "run_attempt_count");
            int G22 = com.bumptech.glide.e.G(l2, "backoff_policy");
            int G23 = com.bumptech.glide.e.G(l2, "backoff_delay_duration");
            int G24 = com.bumptech.glide.e.G(l2, "period_start_time");
            int G25 = com.bumptech.glide.e.G(l2, "minimum_retention_duration");
            int G26 = com.bumptech.glide.e.G(l2, "schedule_requested_at");
            int G27 = com.bumptech.glide.e.G(l2, "run_in_foreground");
            int G28 = com.bumptech.glide.e.G(l2, "out_of_quota_policy");
            int i6 = G17;
            ArrayList arrayList = new ArrayList(l2.getCount());
            while (l2.moveToNext()) {
                String string = l2.getString(G12);
                int i7 = G12;
                String string2 = l2.getString(G14);
                int i8 = G14;
                J0.c cVar = new J0.c();
                int i9 = G4;
                cVar.f1752a = com.bumptech.glide.d.A(l2.getInt(G4));
                if (l2.getInt(G5) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                cVar.f1753b = z5;
                if (l2.getInt(G6) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                cVar.f1754c = z6;
                if (l2.getInt(G7) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                cVar.f1755d = z7;
                if (l2.getInt(G8) != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                cVar.e = z8;
                int i10 = G5;
                int i11 = G6;
                cVar.f1756f = l2.getLong(G9);
                cVar.g = l2.getLong(G10);
                cVar.f1757h = com.bumptech.glide.d.e(l2.getBlob(G11));
                i iVar = new i(string, string2);
                iVar.f2677b = com.bumptech.glide.d.C(l2.getInt(G13));
                iVar.f2679d = l2.getString(G15);
                iVar.e = J0.g.a(l2.getBlob(G16));
                int i12 = i6;
                iVar.f2680f = J0.g.a(l2.getBlob(i12));
                int i13 = G16;
                int i14 = G18;
                iVar.g = l2.getLong(i14);
                i6 = i12;
                int i15 = G19;
                iVar.f2681h = l2.getLong(i15);
                int i16 = G7;
                int i17 = G20;
                iVar.f2682i = l2.getLong(i17);
                int i18 = G21;
                iVar.f2684k = l2.getInt(i18);
                int i19 = G22;
                iVar.f2685l = com.bumptech.glide.d.z(l2.getInt(i19));
                G20 = i17;
                int i20 = G23;
                iVar.f2686m = l2.getLong(i20);
                int i21 = G24;
                iVar.f2687n = l2.getLong(i21);
                G24 = i21;
                int i22 = G25;
                iVar.f2688o = l2.getLong(i22);
                int i23 = G26;
                iVar.f2689p = l2.getLong(i23);
                int i24 = G27;
                if (l2.getInt(i24) != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                iVar.f2690q = z9;
                int i25 = G28;
                iVar.f2691r = com.bumptech.glide.d.B(l2.getInt(i25));
                iVar.f2683j = cVar;
                arrayList.add(iVar);
                G23 = i20;
                G7 = i16;
                G22 = i19;
                G28 = i25;
                G5 = i10;
                G18 = i14;
                G19 = i15;
                G21 = i18;
                G26 = i23;
                G14 = i8;
                G4 = i9;
                G27 = i24;
                G25 = i22;
                G16 = i13;
                G12 = i7;
                G6 = i11;
            }
            l2.close();
            nVar.j();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            l2.close();
            nVar.j();
            throw th;
        }
    }

    public ArrayList d() {
        n nVar;
        int G4;
        int G5;
        int G6;
        int G7;
        int G8;
        int G9;
        int G10;
        int G11;
        int G12;
        int G13;
        int G14;
        int G15;
        int G16;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        n g = n.g(0, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2692a;
        workDatabase_Impl.b();
        Cursor l2 = workDatabase_Impl.l(g);
        try {
            G4 = com.bumptech.glide.e.G(l2, "required_network_type");
            G5 = com.bumptech.glide.e.G(l2, "requires_charging");
            G6 = com.bumptech.glide.e.G(l2, "requires_device_idle");
            G7 = com.bumptech.glide.e.G(l2, "requires_battery_not_low");
            G8 = com.bumptech.glide.e.G(l2, "requires_storage_not_low");
            G9 = com.bumptech.glide.e.G(l2, "trigger_content_update_delay");
            G10 = com.bumptech.glide.e.G(l2, "trigger_max_content_delay");
            G11 = com.bumptech.glide.e.G(l2, "content_uri_triggers");
            G12 = com.bumptech.glide.e.G(l2, "id");
            G13 = com.bumptech.glide.e.G(l2, "state");
            G14 = com.bumptech.glide.e.G(l2, "worker_class_name");
            G15 = com.bumptech.glide.e.G(l2, "input_merger_class_name");
            G16 = com.bumptech.glide.e.G(l2, "input");
            nVar = g;
        } catch (Throwable th) {
            th = th;
            nVar = g;
        }
        try {
            int G17 = com.bumptech.glide.e.G(l2, "output");
            int G18 = com.bumptech.glide.e.G(l2, "initial_delay");
            int G19 = com.bumptech.glide.e.G(l2, "interval_duration");
            int G20 = com.bumptech.glide.e.G(l2, "flex_duration");
            int G21 = com.bumptech.glide.e.G(l2, "run_attempt_count");
            int G22 = com.bumptech.glide.e.G(l2, "backoff_policy");
            int G23 = com.bumptech.glide.e.G(l2, "backoff_delay_duration");
            int G24 = com.bumptech.glide.e.G(l2, "period_start_time");
            int G25 = com.bumptech.glide.e.G(l2, "minimum_retention_duration");
            int G26 = com.bumptech.glide.e.G(l2, "schedule_requested_at");
            int G27 = com.bumptech.glide.e.G(l2, "run_in_foreground");
            int G28 = com.bumptech.glide.e.G(l2, "out_of_quota_policy");
            int i6 = G17;
            ArrayList arrayList = new ArrayList(l2.getCount());
            while (l2.moveToNext()) {
                String string = l2.getString(G12);
                int i7 = G12;
                String string2 = l2.getString(G14);
                int i8 = G14;
                J0.c cVar = new J0.c();
                int i9 = G4;
                cVar.f1752a = com.bumptech.glide.d.A(l2.getInt(G4));
                if (l2.getInt(G5) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                cVar.f1753b = z5;
                if (l2.getInt(G6) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                cVar.f1754c = z6;
                if (l2.getInt(G7) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                cVar.f1755d = z7;
                if (l2.getInt(G8) != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                cVar.e = z8;
                int i10 = G5;
                int i11 = G6;
                cVar.f1756f = l2.getLong(G9);
                cVar.g = l2.getLong(G10);
                cVar.f1757h = com.bumptech.glide.d.e(l2.getBlob(G11));
                i iVar = new i(string, string2);
                iVar.f2677b = com.bumptech.glide.d.C(l2.getInt(G13));
                iVar.f2679d = l2.getString(G15);
                iVar.e = J0.g.a(l2.getBlob(G16));
                int i12 = i6;
                iVar.f2680f = J0.g.a(l2.getBlob(i12));
                int i13 = G16;
                int i14 = G18;
                iVar.g = l2.getLong(i14);
                i6 = i12;
                int i15 = G19;
                iVar.f2681h = l2.getLong(i15);
                int i16 = G7;
                int i17 = G20;
                iVar.f2682i = l2.getLong(i17);
                int i18 = G21;
                iVar.f2684k = l2.getInt(i18);
                int i19 = G22;
                iVar.f2685l = com.bumptech.glide.d.z(l2.getInt(i19));
                G20 = i17;
                int i20 = G23;
                iVar.f2686m = l2.getLong(i20);
                int i21 = G24;
                iVar.f2687n = l2.getLong(i21);
                G24 = i21;
                int i22 = G25;
                iVar.f2688o = l2.getLong(i22);
                int i23 = G26;
                iVar.f2689p = l2.getLong(i23);
                int i24 = G27;
                if (l2.getInt(i24) != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                iVar.f2690q = z9;
                int i25 = G28;
                iVar.f2691r = com.bumptech.glide.d.B(l2.getInt(i25));
                iVar.f2683j = cVar;
                arrayList.add(iVar);
                G23 = i20;
                G7 = i16;
                G22 = i19;
                G28 = i25;
                G5 = i10;
                G18 = i14;
                G19 = i15;
                G21 = i18;
                G26 = i23;
                G14 = i8;
                G4 = i9;
                G27 = i24;
                G25 = i22;
                G16 = i13;
                G12 = i7;
                G6 = i11;
            }
            l2.close();
            nVar.j();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            l2.close();
            nVar.j();
            throw th;
        }
    }

    public int e(String str) {
        n g = n.g(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            g.h(1);
        } else {
            g.f(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2692a;
        workDatabase_Impl.b();
        Cursor l2 = workDatabase_Impl.l(g);
        try {
            int i6 = 0;
            if (l2.moveToFirst()) {
                i6 = com.bumptech.glide.d.C(l2.getInt(0));
            }
            return i6;
        } finally {
            l2.close();
            g.j();
        }
    }

    public ArrayList f() {
        n g = n.g(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        g.h(1);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2692a;
        workDatabase_Impl.b();
        Cursor l2 = workDatabase_Impl.l(g);
        try {
            ArrayList arrayList = new ArrayList(l2.getCount());
            while (l2.moveToNext()) {
                arrayList.add(l2.getString(0));
            }
            return arrayList;
        } finally {
            l2.close();
            g.j();
        }
    }

    public ArrayList g() {
        n g = n.g(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
        g.f(1, "offline_ping_sender_work");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2692a;
        workDatabase_Impl.b();
        Cursor l2 = workDatabase_Impl.l(g);
        try {
            ArrayList arrayList = new ArrayList(l2.getCount());
            while (l2.moveToNext()) {
                arrayList.add(l2.getString(0));
            }
            return arrayList;
        } finally {
            l2.close();
            g.j();
        }
    }

    public i h(String str) {
        n nVar;
        int G4;
        int G5;
        int G6;
        int G7;
        int G8;
        int G9;
        int G10;
        int G11;
        int G12;
        int G13;
        int G14;
        int G15;
        int G16;
        i iVar;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        n g = n.g(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?");
        if (str == null) {
            g.h(1);
        } else {
            g.f(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2692a;
        workDatabase_Impl.b();
        Cursor l2 = workDatabase_Impl.l(g);
        try {
            G4 = com.bumptech.glide.e.G(l2, "required_network_type");
            G5 = com.bumptech.glide.e.G(l2, "requires_charging");
            G6 = com.bumptech.glide.e.G(l2, "requires_device_idle");
            G7 = com.bumptech.glide.e.G(l2, "requires_battery_not_low");
            G8 = com.bumptech.glide.e.G(l2, "requires_storage_not_low");
            G9 = com.bumptech.glide.e.G(l2, "trigger_content_update_delay");
            G10 = com.bumptech.glide.e.G(l2, "trigger_max_content_delay");
            G11 = com.bumptech.glide.e.G(l2, "content_uri_triggers");
            G12 = com.bumptech.glide.e.G(l2, "id");
            G13 = com.bumptech.glide.e.G(l2, "state");
            G14 = com.bumptech.glide.e.G(l2, "worker_class_name");
            G15 = com.bumptech.glide.e.G(l2, "input_merger_class_name");
            G16 = com.bumptech.glide.e.G(l2, "input");
            nVar = g;
        } catch (Throwable th) {
            th = th;
            nVar = g;
        }
        try {
            int G17 = com.bumptech.glide.e.G(l2, "output");
            int G18 = com.bumptech.glide.e.G(l2, "initial_delay");
            int G19 = com.bumptech.glide.e.G(l2, "interval_duration");
            int G20 = com.bumptech.glide.e.G(l2, "flex_duration");
            int G21 = com.bumptech.glide.e.G(l2, "run_attempt_count");
            int G22 = com.bumptech.glide.e.G(l2, "backoff_policy");
            int G23 = com.bumptech.glide.e.G(l2, "backoff_delay_duration");
            int G24 = com.bumptech.glide.e.G(l2, "period_start_time");
            int G25 = com.bumptech.glide.e.G(l2, "minimum_retention_duration");
            int G26 = com.bumptech.glide.e.G(l2, "schedule_requested_at");
            int G27 = com.bumptech.glide.e.G(l2, "run_in_foreground");
            int G28 = com.bumptech.glide.e.G(l2, "out_of_quota_policy");
            if (l2.moveToFirst()) {
                String string = l2.getString(G12);
                String string2 = l2.getString(G14);
                J0.c cVar = new J0.c();
                cVar.f1752a = com.bumptech.glide.d.A(l2.getInt(G4));
                if (l2.getInt(G5) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                cVar.f1753b = z5;
                if (l2.getInt(G6) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                cVar.f1754c = z6;
                if (l2.getInt(G7) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                cVar.f1755d = z7;
                if (l2.getInt(G8) != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                cVar.e = z8;
                cVar.f1756f = l2.getLong(G9);
                cVar.g = l2.getLong(G10);
                cVar.f1757h = com.bumptech.glide.d.e(l2.getBlob(G11));
                iVar = new i(string, string2);
                iVar.f2677b = com.bumptech.glide.d.C(l2.getInt(G13));
                iVar.f2679d = l2.getString(G15);
                iVar.e = J0.g.a(l2.getBlob(G16));
                iVar.f2680f = J0.g.a(l2.getBlob(G17));
                iVar.g = l2.getLong(G18);
                iVar.f2681h = l2.getLong(G19);
                iVar.f2682i = l2.getLong(G20);
                iVar.f2684k = l2.getInt(G21);
                iVar.f2685l = com.bumptech.glide.d.z(l2.getInt(G22));
                iVar.f2686m = l2.getLong(G23);
                iVar.f2687n = l2.getLong(G24);
                iVar.f2688o = l2.getLong(G25);
                iVar.f2689p = l2.getLong(G26);
                if (l2.getInt(G27) != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                iVar.f2690q = z9;
                iVar.f2691r = com.bumptech.glide.d.B(l2.getInt(G28));
                iVar.f2683j = cVar;
            } else {
                iVar = null;
            }
            l2.close();
            nVar.j();
            return iVar;
        } catch (Throwable th2) {
            th = th2;
            l2.close();
            nVar.j();
            throw th;
        }
    }

    public void i(String str, long j6) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2692a;
        workDatabase_Impl.b();
        e eVar = (e) this.f2697h;
        C2230j a6 = eVar.a();
        a6.o(1, j6);
        if (str == null) {
            a6.h(2);
        } else {
            a6.f(2, str);
        }
        workDatabase_Impl.c();
        try {
            a6.c();
            workDatabase_Impl.m();
        } finally {
            workDatabase_Impl.j();
            eVar.c(a6);
        }
    }

    public void j(String str, J0.g gVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2692a;
        workDatabase_Impl.b();
        e eVar = (e) this.f2695d;
        C2230j a6 = eVar.a();
        byte[] c6 = J0.g.c(gVar);
        if (c6 == null) {
            a6.h(1);
        } else {
            a6.q(1, c6);
        }
        if (str == null) {
            a6.h(2);
        } else {
            a6.f(2, str);
        }
        workDatabase_Impl.c();
        try {
            a6.c();
            workDatabase_Impl.m();
        } finally {
            workDatabase_Impl.j();
            eVar.c(a6);
        }
    }

    public void k(String str, long j6) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2692a;
        workDatabase_Impl.b();
        e eVar = (e) this.e;
        C2230j a6 = eVar.a();
        a6.o(1, j6);
        if (str == null) {
            a6.h(2);
        } else {
            a6.f(2, str);
        }
        workDatabase_Impl.c();
        try {
            a6.c();
            workDatabase_Impl.m();
        } finally {
            workDatabase_Impl.j();
            eVar.c(a6);
        }
    }

    public void l(int i6, String... strArr) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2692a;
        workDatabase_Impl.b();
        StringBuilder sb = new StringBuilder("UPDATE workspec SET state=? WHERE id IN (");
        int length = strArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            sb.append("?");
            if (i7 < length - 1) {
                sb.append(",");
            }
        }
        sb.append(")");
        String sb2 = sb.toString();
        I4.d.e(sb2, "sql");
        workDatabase_Impl.a();
        workDatabase_Impl.b();
        C2230j g = workDatabase_Impl.g().v().g(sb2);
        g.o(1, com.bumptech.glide.d.W(i6));
        int i8 = 2;
        for (String str : strArr) {
            if (str == null) {
                g.h(i8);
            } else {
                g.f(i8, str);
            }
            i8++;
        }
        workDatabase_Impl.c();
        try {
            g.c();
            workDatabase_Impl.m();
        } finally {
            workDatabase_Impl.j();
        }
    }

    public synchronized C0494bw m(Eq eq) {
        try {
            if (!((AtomicBoolean) this.g).getAndSet(true)) {
                if (((List) eq.f7933b.f23487k).isEmpty()) {
                    ((C0494bw) this.f2696f).g(new Xl(3, Xn.a(eq)));
                } else {
                    this.f2698i = eq;
                    this.f2697h = new Ln(eq, (Tn) this.f2695d, (C0494bw) this.f2696f);
                    ((Tn) this.f2695d).e((List) eq.f7933b.f23487k);
                    C1539zq a6 = ((Ln) this.f2697h).a();
                    while (a6 != null) {
                        r(a6);
                        a6 = ((Ln) this.f2697h).a();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (C0494bw) this.f2696f;
    }

    public LinkedHashMap n(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap);
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String str3 = (String) linkedHashMap3.get(str);
            C1381w7 c1381w7 = (C1381w7) ((HashMap) this.f2694c).get(str);
            if (c1381w7 == null) {
                c1381w7 = C1381w7.f15112b;
            }
            linkedHashMap3.put(str, c1381w7.a(str3, str2));
        }
        return linkedHashMap3;
    }

    public C1500yv o(String str, String str2) {
        Context context = (Context) this.f2693b;
        InterfaceC1320ur j6 = K.j(context, 11);
        j6.d();
        C1040oa p5 = r.f67A.f81p.p(context, (E1.a) this.f2694c, ((C1308uf) this.f2692a).A());
        C0515ca c0515ca = AbstractC0996na.f13248b;
        A1.c a6 = p5.a("google.afma.response.normalize", c0515ca, c0515ca);
        Tv Q5 = At.Q("");
        C1215sa c1215sa = new C1215sa(6, str, str2);
        Wv wv = (Wv) this.e;
        C1500yv Z5 = At.Z(At.Z(At.Z(Q5, c1215sa, wv), new D9(10, a6), wv), new D9(11, this), wv);
        L.h0(Z5, (RunnableC1496yr) this.g, j6, false);
        return Z5;
    }

    public String p(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && "unknown".equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put((String) this.f2696f));
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            E1.k.h("Failed to update the ad types for rendering. ".concat(e.toString()));
            return str;
        }
    }

    public void r(C1539zq c1539zq) {
        W2.a N5;
        synchronized (this) {
            Iterator it = c1539zq.f15943a.iterator();
            while (true) {
                if (it.hasNext()) {
                    InterfaceC0615en a6 = ((Ug) this.f2694c).a(c1539zq.f15945b, (String) it.next());
                    if (a6 != null && a6.b((Eq) this.f2698i, c1539zq)) {
                        N5 = At.a0(a6.a((Eq) this.f2698i, c1539zq), c1539zq.f15934R, TimeUnit.MILLISECONDS, (ScheduledExecutorService) this.f2693b);
                        break;
                    }
                } else {
                    N5 = At.N(new Xl(3));
                    break;
                }
            }
        }
        ((Tn) this.f2695d).b((Eq) this.f2698i, c1539zq, N5, (Mr) this.e);
        N5.a(new Rv(0, N5, new C0339Ob(this, c1539zq, 25, false)), (Wv) this.f2692a);
    }

    public void t(LinkedHashMap linkedHashMap, C1469y7 c1469y7) {
        FileOutputStream fileOutputStream;
        Uri.Builder buildUpon = Uri.parse((String) this.f2695d).buildUpon();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        String uri = buildUpon.build().toString();
        if (c1469y7 != null) {
            StringBuilder sb = new StringBuilder(uri);
            String str = c1469y7.f15510k;
            if (!TextUtils.isEmpty(str)) {
                sb.append("&it=");
                sb.append(str);
            }
            String str2 = c1469y7.f15511l;
            if (!TextUtils.isEmpty(str2)) {
                sb.append("&blat=");
                sb.append(str2);
            }
            uri = sb.toString();
        }
        if (((AtomicBoolean) this.f2697h).get()) {
            File file = (File) this.f2698i;
            if (file != null) {
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        try {
                            fileOutputStream = new FileOutputStream(file, true);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    E1.k.j(5);
                }
                try {
                    fileOutputStream.write(uri.getBytes());
                    fileOutputStream.write(10);
                    fileOutputStream.close();
                    return;
                } catch (IOException unused3) {
                    fileOutputStream2 = fileOutputStream;
                    E1.k.j(5);
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused4) {
                            E1.k.j(5);
                        }
                    }
                    throw th;
                }
            }
            E1.k.h("CsiReporter: File doesn't exist. Cannot write CSI data to file.");
            return;
        }
        J j6 = r.f67A.f70c;
        J.j((Context) this.e, (String) this.f2696f, uri);
    }

    public j() {
        this.f2692a = new ArrayBlockingQueue(100);
        this.f2693b = new LinkedHashMap();
        this.f2694c = new HashMap();
        this.g = new HashSet(Arrays.asList("noop", "activeViewPingSent", "viewabilityChanged", "visibilityChanged"));
    }

    public j(WorkDatabase_Impl workDatabase_Impl) {
        this.f2692a = workDatabase_Impl;
        this.f2693b = new b(workDatabase_Impl, 5);
        this.f2694c = new e(workDatabase_Impl, 3);
        this.f2695d = new e(workDatabase_Impl, 4);
        this.e = new e(workDatabase_Impl, 5);
        this.f2696f = new e(workDatabase_Impl, 6);
        this.g = new e(workDatabase_Impl, 7);
        this.f2697h = new e(workDatabase_Impl, 8);
        this.f2698i = new e(workDatabase_Impl, 9);
        new e(workDatabase_Impl, 10);
    }
}

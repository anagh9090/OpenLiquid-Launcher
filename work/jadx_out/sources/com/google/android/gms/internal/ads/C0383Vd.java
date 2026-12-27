package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Vd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0383Vd {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f10677a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10678b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10679c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10680d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f10681f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f10682h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f10683i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f10684j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f10685k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f10686l;

    /* renamed from: m, reason: collision with root package name */
    public final long f10687m;

    /* renamed from: n, reason: collision with root package name */
    public final long f10688n;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0383Vd(String str) {
        long j6;
        long j7;
        JSONObject jSONObject = null;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
            }
        }
        this.f10677a = a(jSONObject, "aggressive_media_codec_release", AbstractC1293u7.f14422C);
        this.f10678b = b(jSONObject, "byte_buffer_precache_limit", AbstractC1293u7.f14606i);
        this.f10679c = b(jSONObject, "exo_cache_buffer_size", AbstractC1293u7.f14652q);
        this.f10680d = b(jSONObject, "exo_connect_timeout_millis", AbstractC1293u7.e);
        C1161r7 c1161r7 = AbstractC1293u7.f14577d;
        if (jSONObject != null) {
            try {
                jSONObject.getString("exo_player_version");
            } catch (JSONException unused2) {
            }
            this.e = b(jSONObject, "exo_read_timeout_millis", AbstractC1293u7.f14589f);
            this.f10681f = b(jSONObject, "load_check_interval_bytes", AbstractC1293u7.g);
            this.g = b(jSONObject, "player_precache_limit", AbstractC1293u7.f14600h);
            this.f10682h = b(jSONObject, "socket_receive_buffer_size", AbstractC1293u7.f14613j);
            this.f10683i = a(jSONObject, "use_cache_data_source", AbstractC1293u7.f14498P3);
            b(jSONObject, "min_retry_count", AbstractC1293u7.f14619k);
            this.f10684j = a(jSONObject, "treat_load_exception_as_non_fatal", AbstractC1293u7.f14630m);
            this.f10685k = a(jSONObject, "enable_multiple_video_playback", AbstractC1293u7.f14451H1);
            this.f10686l = a(jSONObject, "use_range_http_data_source", AbstractC1293u7.f14463J1);
            C1161r7 c1161r72 = AbstractC1293u7.f14468K1;
            if (jSONObject != null) {
                try {
                    j6 = jSONObject.getLong("range_http_data_source_high_water_mark");
                } catch (JSONException unused3) {
                }
                this.f10687m = j6;
                C1161r7 c1161r73 = AbstractC1293u7.L1;
                if (jSONObject != null) {
                    try {
                        j7 = jSONObject.getLong("range_http_data_source_low_water_mark");
                    } catch (JSONException unused4) {
                    }
                    this.f10688n = j7;
                }
                j7 = ((Long) B1.r.f441d.f444c.a(c1161r73)).longValue();
                this.f10688n = j7;
            }
            j6 = ((Long) B1.r.f441d.f444c.a(c1161r72)).longValue();
            this.f10687m = j6;
            C1161r7 c1161r732 = AbstractC1293u7.L1;
            if (jSONObject != null) {
            }
            j7 = ((Long) B1.r.f441d.f444c.a(c1161r732)).longValue();
            this.f10688n = j7;
        }
        this.e = b(jSONObject, "exo_read_timeout_millis", AbstractC1293u7.f14589f);
        this.f10681f = b(jSONObject, "load_check_interval_bytes", AbstractC1293u7.g);
        this.g = b(jSONObject, "player_precache_limit", AbstractC1293u7.f14600h);
        this.f10682h = b(jSONObject, "socket_receive_buffer_size", AbstractC1293u7.f14613j);
        this.f10683i = a(jSONObject, "use_cache_data_source", AbstractC1293u7.f14498P3);
        b(jSONObject, "min_retry_count", AbstractC1293u7.f14619k);
        this.f10684j = a(jSONObject, "treat_load_exception_as_non_fatal", AbstractC1293u7.f14630m);
        this.f10685k = a(jSONObject, "enable_multiple_video_playback", AbstractC1293u7.f14451H1);
        this.f10686l = a(jSONObject, "use_range_http_data_source", AbstractC1293u7.f14463J1);
        C1161r7 c1161r722 = AbstractC1293u7.f14468K1;
        if (jSONObject != null) {
        }
        j6 = ((Long) B1.r.f441d.f444c.a(c1161r722)).longValue();
        this.f10687m = j6;
        C1161r7 c1161r7322 = AbstractC1293u7.L1;
        if (jSONObject != null) {
        }
        j7 = ((Long) B1.r.f441d.f444c.a(c1161r7322)).longValue();
        this.f10688n = j7;
    }

    public static final boolean a(JSONObject jSONObject, String str, C1161r7 c1161r7) {
        boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(c1161r7)).booleanValue();
        if (jSONObject != null) {
            try {
                return jSONObject.getBoolean(str);
            } catch (JSONException unused) {
            }
        }
        return booleanValue;
    }

    public static final int b(JSONObject jSONObject, String str, C1161r7 c1161r7) {
        if (jSONObject != null) {
            try {
                return jSONObject.getInt(str);
            } catch (JSONException unused) {
            }
        }
        return ((Integer) B1.r.f441d.f444c.a(c1161r7)).intValue();
    }
}

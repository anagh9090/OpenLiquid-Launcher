package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.mg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0958mg implements InterfaceC0952ma {

    /* renamed from: k, reason: collision with root package name */
    public final Context f13137k;

    /* renamed from: l, reason: collision with root package name */
    public final C5 f13138l;

    /* renamed from: m, reason: collision with root package name */
    public final PowerManager f13139m;

    public C0958mg(Context context, C5 c52) {
        this.f13137k = context;
        this.f13138l = c52;
        this.f13139m = (PowerManager) context.getSystemService("power");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0221  */
    @Override // com.google.android.gms.internal.ads.InterfaceC0952ma
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject l(C1002ng c1002ng) {
        float f6;
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        D5 d52 = c1002ng.e;
        if (d52 == null) {
            jSONObject = new JSONObject();
        } else {
            C5 c52 = this.f13138l;
            if (c52.f7439b != null) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject put = jSONObject3.put("afmaVersion", c52.f7441d).put("activeViewJSON", c52.f7439b).put("timestamp", c1002ng.f13273c).put("adFormat", c52.f7438a).put("hashCode", c52.f7440c).put("isMraid", false).put("isStopped", false).put("isPaused", c1002ng.f13272b).put("isNative", c52.e).put("isScreenOn", this.f13139m.isInteractive()).put("appMuted", A1.r.f67A.f73h.d()).put("appVolume", r5.f73h.a());
                Context context = this.f13137k;
                AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                if (audioManager != null) {
                    int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamMaxVolume != 0) {
                        f6 = streamVolume / streamMaxVolume;
                        put.put("deviceVolume", f6);
                        Rect rect = new Rect();
                        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
                        rect.right = defaultDisplay.getWidth();
                        rect.bottom = defaultDisplay.getHeight();
                        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                        JSONObject put2 = jSONObject3.put("windowVisibility", d52.f7595b).put("isAttachedToWindow", d52.f7594a);
                        JSONObject jSONObject4 = new JSONObject();
                        Rect rect2 = d52.f7596c;
                        JSONObject put3 = put2.put("viewBox", jSONObject4.put("top", rect2.top).put("bottom", rect2.bottom).put("left", rect2.left).put("right", rect2.right));
                        JSONObject jSONObject5 = new JSONObject();
                        Rect rect3 = d52.f7597d;
                        JSONObject put4 = put3.put("adBox", jSONObject5.put("top", rect3.top).put("bottom", rect3.bottom).put("left", rect3.left).put("right", rect3.right));
                        JSONObject jSONObject6 = new JSONObject();
                        Rect rect4 = d52.e;
                        JSONObject put5 = put4.put("globalVisibleBox", jSONObject6.put("top", rect4.top).put("bottom", rect4.bottom).put("left", rect4.left).put("right", rect4.right)).put("globalVisibleBoxVisible", d52.f7598f);
                        JSONObject jSONObject7 = new JSONObject();
                        Rect rect5 = d52.g;
                        JSONObject put6 = put5.put("localVisibleBox", jSONObject7.put("top", rect5.top).put("bottom", rect5.bottom).put("left", rect5.left).put("right", rect5.right)).put("localVisibleBoxVisible", d52.f7599h);
                        JSONObject jSONObject8 = new JSONObject();
                        Rect rect6 = d52.f7600i;
                        put6.put("hitBox", jSONObject8.put("top", rect6.top).put("bottom", rect6.bottom).put("left", rect6.left).put("right", rect6.right)).put("screenDensity", displayMetrics.density);
                        jSONObject3.put("isVisible", c1002ng.f13271a);
                        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14596g1)).booleanValue()) {
                            JSONArray jSONArray2 = new JSONArray();
                            List<Rect> list = d52.f7602k;
                            if (list != null) {
                                for (Rect rect7 : list) {
                                    jSONArray2.put(new JSONObject().put("top", rect7.top).put("bottom", rect7.bottom).put("left", rect7.left).put("right", rect7.right));
                                }
                            }
                            jSONObject3.put("scrollableContainerBoxes", jSONArray2);
                        }
                        if (!TextUtils.isEmpty(c1002ng.f13274d)) {
                            jSONObject3.put("doneReasonCode", "u");
                        }
                        jSONObject = jSONObject3;
                    }
                }
                f6 = 0.0f;
                put.put("deviceVolume", f6);
                Rect rect8 = new Rect();
                Display defaultDisplay2 = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
                rect8.right = defaultDisplay2.getWidth();
                rect8.bottom = defaultDisplay2.getHeight();
                DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                JSONObject put22 = jSONObject3.put("windowVisibility", d52.f7595b).put("isAttachedToWindow", d52.f7594a);
                JSONObject jSONObject42 = new JSONObject();
                Rect rect22 = d52.f7596c;
                JSONObject put32 = put22.put("viewBox", jSONObject42.put("top", rect22.top).put("bottom", rect22.bottom).put("left", rect22.left).put("right", rect22.right));
                JSONObject jSONObject52 = new JSONObject();
                Rect rect32 = d52.f7597d;
                JSONObject put42 = put32.put("adBox", jSONObject52.put("top", rect32.top).put("bottom", rect32.bottom).put("left", rect32.left).put("right", rect32.right));
                JSONObject jSONObject62 = new JSONObject();
                Rect rect42 = d52.e;
                JSONObject put52 = put42.put("globalVisibleBox", jSONObject62.put("top", rect42.top).put("bottom", rect42.bottom).put("left", rect42.left).put("right", rect42.right)).put("globalVisibleBoxVisible", d52.f7598f);
                JSONObject jSONObject72 = new JSONObject();
                Rect rect52 = d52.g;
                JSONObject put62 = put52.put("localVisibleBox", jSONObject72.put("top", rect52.top).put("bottom", rect52.bottom).put("left", rect52.left).put("right", rect52.right)).put("localVisibleBoxVisible", d52.f7599h);
                JSONObject jSONObject82 = new JSONObject();
                Rect rect62 = d52.f7600i;
                put62.put("hitBox", jSONObject82.put("top", rect62.top).put("bottom", rect62.bottom).put("left", rect62.left).put("right", rect62.right)).put("screenDensity", displayMetrics2.density);
                jSONObject3.put("isVisible", c1002ng.f13271a);
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14596g1)).booleanValue()) {
                }
                if (!TextUtils.isEmpty(c1002ng.f13274d)) {
                }
                jSONObject = jSONObject3;
            } else {
                throw new JSONException("Active view Info cannot be null.");
            }
        }
        jSONArray.put(jSONObject);
        jSONObject2.put("units", jSONArray);
        return jSONObject2;
    }
}

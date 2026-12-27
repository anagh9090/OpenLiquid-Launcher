package com.google.android.gms.internal.ads;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.js, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0838js {

    /* renamed from: a, reason: collision with root package name */
    public static WindowManager f12713a;

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f12714b = {"x", "y", "width", "height"};

    /* renamed from: c, reason: collision with root package name */
    public static float f12715c = Resources.getSystem().getDisplayMetrics().density;

    public static JSONObject a(int i6, int i7, int i8, int i9) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", i6 / f12715c);
            jSONObject.put("y", i7 / f12715c);
            jSONObject.put("width", i8 / f12715c);
            jSONObject.put("height", i9 / f12715c);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static void b(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
                jSONObject.put("childViews", optJSONArray);
            }
            optJSONArray.put(jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static void c(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException unused) {
        }
    }

    public static void d(JSONObject jSONObject) {
        float f6;
        float f7;
        if (f12713a != null) {
            Point point = new Point(0, 0);
            f12713a.getDefaultDisplay().getRealSize(point);
            float f8 = point.x;
            float f9 = f12715c;
            f6 = f8 / f9;
            f7 = point.y / f9;
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        try {
            jSONObject.put("width", f6);
            jSONObject.put("height", f7);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static boolean e(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null || jSONObject2 != null) {
            if (jSONObject != null && jSONObject2 != null) {
                String[] strArr = f12714b;
                int i6 = 0;
                while (true) {
                    if (i6 < 4) {
                        String str = strArr[i6];
                        if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                            break;
                        }
                        i6++;
                    } else if (jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", "")) && Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice"))) && Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")))) {
                        JSONArray optJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
                        JSONArray optJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
                        if (optJSONArray != null || optJSONArray2 != null) {
                            if ((optJSONArray == null && optJSONArray2 == null) || (optJSONArray != null && optJSONArray2 != null && optJSONArray.length() == optJSONArray2.length())) {
                                for (int i7 = 0; i7 < optJSONArray.length(); i7++) {
                                    if (!optJSONArray.optString(i7, "").equals(optJSONArray2.optString(i7, ""))) {
                                        break;
                                    }
                                }
                            }
                        }
                        JSONArray optJSONArray3 = jSONObject.optJSONArray("childViews");
                        JSONArray optJSONArray4 = jSONObject2.optJSONArray("childViews");
                        if (optJSONArray3 != null || optJSONArray4 != null) {
                            if ((optJSONArray3 == null && optJSONArray4 == null) || (optJSONArray3 != null && optJSONArray4 != null && optJSONArray3.length() == optJSONArray4.length())) {
                                for (int i8 = 0; i8 < optJSONArray3.length(); i8++) {
                                    if (e(optJSONArray3.optJSONObject(i8), optJSONArray4.optJSONObject(i8))) {
                                    }
                                }
                                return true;
                            }
                        } else {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}

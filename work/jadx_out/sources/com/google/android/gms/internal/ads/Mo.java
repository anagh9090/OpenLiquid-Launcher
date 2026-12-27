package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import y1.C2249a;

/* loaded from: classes.dex */
public final class Mo implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9365a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9366b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9367c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f9368d;

    public /* synthetic */ Mo(Object obj, Object obj2, Object obj3, int i6) {
        this.f9365a = i6;
        this.f9366b = obj;
        this.f9367c = obj2;
        this.f9368d = obj3;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ComponentName componentName;
        ComponentName componentName2;
        boolean z5;
        switch (this.f9365a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                if (((Boolean) Y7.f11023a.t()).booleanValue()) {
                    Bundle bundle2 = new Bundle();
                    com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                    String str = null;
                    try {
                        ActivityManager activityManager = (ActivityManager) ((Context) this.f9366b).getSystemService("activity");
                        if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && !runningTasks.isEmpty() && (runningTaskInfo = runningTasks.get(0)) != null) {
                            componentName = runningTaskInfo.topActivity;
                            if (componentName != null) {
                                componentName2 = runningTaskInfo.topActivity;
                                str = componentName2.getClassName();
                            }
                        }
                    } catch (Exception unused) {
                    }
                    bundle2.putString("activity", str);
                    Bundle bundle3 = new Bundle();
                    B1.Y0 y02 = (B1.Y0) this.f9367c;
                    bundle3.putInt("width", y02.f367o);
                    bundle3.putInt("height", y02.f364l);
                    bundle2.putBundle("size", bundle3);
                    ArrayList arrayList = (ArrayList) this.f9368d;
                    if (!arrayList.isEmpty()) {
                        bundle2.putParcelableArray("parents", (Parcelable[]) arrayList.toArray(new Parcelable[arrayList.size()]));
                    }
                    bundle.putBundle("view_hierarchy", bundle2);
                    return;
                }
                return;
            case 1:
                Bundle bundle4 = (Bundle) obj;
                bundle4.putString("consent_string", (String) this.f9366b);
                bundle4.putString("fc_consent", (String) this.f9367c);
                bundle4.putBundle("iab_consent_info", (Bundle) this.f9368d);
                return;
            default:
                A1.e eVar = (A1.e) this.f9368d;
                try {
                    JSONObject i02 = android.support.v4.media.session.i.i0("pii", (JSONObject) obj);
                    C2249a c2249a = (C2249a) this.f9366b;
                    if (c2249a != null) {
                        String str2 = c2249a.f25115a;
                        if (!TextUtils.isEmpty(str2)) {
                            i02.put("rdid", str2);
                            i02.put("is_lat", c2249a.f25116b);
                            i02.put("idtype", "adid");
                            String str3 = (String) eVar.f15m;
                            long j7 = eVar.f14l;
                            if (str3 != null && j7 >= 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                i02.put("paidv1_id_android_3p", str3);
                                i02.put("paidv1_creation_time_android_3p", j7);
                            }
                            return;
                        }
                    }
                    String str4 = (String) this.f9367c;
                    if (str4 != null) {
                        i02.put("pdid", str4);
                        i02.put("pdidtype", "ssaid");
                    }
                    return;
                } catch (JSONException unused2) {
                    com.google.android.gms.ads.internal.util.E.l();
                    return;
                }
        }
    }
}

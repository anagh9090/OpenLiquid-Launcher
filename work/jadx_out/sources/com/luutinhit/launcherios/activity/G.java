package com.luutinhit.launcherios.activity;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import w3.k0;

/* loaded from: classes.dex */
public final /* synthetic */ class G implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19751k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WallpaperActivity f19752l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f19753m;

    public /* synthetic */ G(WallpaperActivity wallpaperActivity, int i6, int i7) {
        this.f19751k = i7;
        this.f19752l = wallpaperActivity;
        this.f19753m = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        String str;
        String str2;
        E3.t tVar;
        E3.t tVar2;
        switch (this.f19751k) {
            case 0:
                WallpaperActivity wallpaperActivity = this.f19752l;
                int i6 = this.f19753m;
                if (!wallpaperActivity.f20014x0 && i6 == wallpaperActivity.f20008r0.get()) {
                    List C2 = wallpaperActivity.f19979N.C(true);
                    if (!C2.isEmpty()) {
                        wallpaperActivity.f20013w0 = true;
                        wallpaperActivity.f20004n0.post(new L(wallpaperActivity, i6, C2, 2));
                    }
                    S3.j jVar = wallpaperActivity.f19979N;
                    synchronized (jVar) {
                        arrayList = new ArrayList();
                        if ("all".equals(jVar.f3121l) && jVar.f3122m.isEmpty()) {
                            k0 k0Var = jVar.f3112a;
                            if (jVar.f3120k) {
                                str = "tablet_land";
                            } else {
                                str = "phone_port";
                            }
                            String f6 = k0Var.f("wallpaper_cc0_scenic_v5_".concat(str));
                            if (f6 != null && !f6.isEmpty()) {
                                try {
                                    JSONArray jSONArray = new JSONArray(f6);
                                    for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                                        JSONObject optJSONObject = jSONArray.optJSONObject(i7);
                                        if (optJSONObject != null) {
                                            String optString = optJSONObject.optString("k", "");
                                            String optString2 = optJSONObject.optString("t", "");
                                            String optString3 = optJSONObject.optString("p", "");
                                            String optString4 = optJSONObject.optString("f", "");
                                            String optString5 = optJSONObject.optString("c", "nature");
                                            if (!optString.isEmpty() && !optString2.isEmpty() && !optString3.isEmpty()) {
                                                if (optString4.isEmpty()) {
                                                    str2 = optString3;
                                                } else {
                                                    str2 = optString4;
                                                }
                                                S3.c cVar = new S3.c(1, optString, optString2, optString3, str2, optString5, "");
                                                jVar.b(arrayList, cVar);
                                                jVar.w(optString5, cVar);
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    th.getMessage();
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        wallpaperActivity.f20004n0.post(new K(wallpaperActivity, i6, arrayList, 1));
                    }
                    wallpaperActivity.U(i6, false);
                    return;
                }
                return;
            case 1:
                WallpaperActivity wallpaperActivity2 = this.f19752l;
                int i8 = this.f19753m;
                if (!wallpaperActivity2.f20014x0 && i8 == wallpaperActivity2.f20008r0.get() && (tVar = wallpaperActivity2.f19984S) != null) {
                    tVar.u(true);
                    return;
                }
                return;
            default:
                WallpaperActivity wallpaperActivity3 = this.f19752l;
                int i9 = this.f19753m;
                if (!wallpaperActivity3.f20014x0 && i9 == wallpaperActivity3.f20008r0.get() && (tVar2 = wallpaperActivity3.f19984S) != null) {
                    tVar2.u(false);
                    return;
                }
                return;
        }
    }
}

package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.fd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC0649fd implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12121k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f12122l;

    /* renamed from: m, reason: collision with root package name */
    public Object f12123m;

    public /* synthetic */ SharedPreferencesOnSharedPreferenceChangeListenerC0649fd(int i6, Object obj, String str) {
        this.f12121k = i6;
        this.f12123m = obj;
        this.f12122l = str;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        switch (this.f12121k) {
            case 0:
                synchronized (((C0693gd) this.f12123m)) {
                    try {
                        ArrayList arrayList = ((C0693gd) this.f12123m).f12260b;
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            C0605ed c0605ed = (C0605ed) obj;
                            String str2 = (String) this.f12122l;
                            C0693gd c0693gd = c0605ed.f12017a;
                            HashMap hashMap = c0605ed.f12018b;
                            c0693gd.getClass();
                            if (hashMap.containsKey(str2) && ((Set) hashMap.get(str2)).contains(str)) {
                                C1049oj c1049oj = c0693gd.f12262d;
                                ((C0162a) c1049oj.f13419l).getClass();
                                ((C0394Xc) c1049oj.f13420m).a(-1, System.currentTimeMillis());
                            }
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                C1007nl c1007nl = (C1007nl) this.f12123m;
                c1007nl.f13296j.set(e5.b.V(c1007nl.f13290b, (String) this.f12122l));
                return;
            default:
                if (str != null && ((List) this.f12123m).contains(str)) {
                    try {
                        Object obj2 = sharedPreferences.getAll().get(str);
                        JSONObject jSONObject = (JSONObject) this.f12122l;
                        if (obj2 == null) {
                            jSONObject.remove(str);
                        } else {
                            jSONObject.put(str, obj2);
                        }
                        return;
                    } catch (JSONException e) {
                        A1.r.f67A.g.h("InspectorSharedPreferenceCollector.onSharedPreferenceChanged", e);
                        return;
                    }
                }
                return;
        }
    }

    public SharedPreferencesOnSharedPreferenceChangeListenerC0649fd() {
        this.f12121k = 2;
        this.f12122l = new JSONObject();
    }
}

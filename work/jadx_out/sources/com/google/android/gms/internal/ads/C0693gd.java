package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.gd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0693gd {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f12259a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f12260b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final Context f12261c;

    /* renamed from: d, reason: collision with root package name */
    public final C1049oj f12262d;

    public C0693gd(Context context, C1049oj c1049oj) {
        this.f12261c = context;
        this.f12262d = c1049oj;
    }

    public final synchronized void a(String str) {
        SharedPreferences sharedPreferences;
        try {
            if (this.f12259a.containsKey(str)) {
                return;
            }
            if (Objects.equals(str, "__default__")) {
                sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f12261c);
            } else {
                sharedPreferences = this.f12261c.getSharedPreferences(str, 0);
            }
            SharedPreferencesOnSharedPreferenceChangeListenerC0649fd sharedPreferencesOnSharedPreferenceChangeListenerC0649fd = new SharedPreferencesOnSharedPreferenceChangeListenerC0649fd(0, this, str);
            this.f12259a.put(str, sharedPreferencesOnSharedPreferenceChangeListenerC0649fd);
            sharedPreferences.registerOnSharedPreferenceChangeListener(sharedPreferencesOnSharedPreferenceChangeListenerC0649fd);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(C0605ed c0605ed) {
        this.f12260b.add(c0605ed);
    }
}

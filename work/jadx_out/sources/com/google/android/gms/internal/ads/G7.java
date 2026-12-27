package com.google.android.gms.internal.ads;

import java.util.HashSet;

/* loaded from: classes.dex */
public abstract class G7 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f8269a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public static String f8270b = "media3.common";

    public static synchronized void a(String str) {
        synchronized (G7.class) {
            if (f8269a.add(str)) {
                f8270b = f8270b + ", " + str;
            }
        }
    }
}

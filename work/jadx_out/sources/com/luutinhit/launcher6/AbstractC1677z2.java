package com.luutinhit.launcher6;

import android.net.Uri;
import android.provider.BaseColumns;

/* renamed from: com.luutinhit.launcher6.z2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1677z2 implements BaseColumns {

    /* renamed from: a, reason: collision with root package name */
    public static final Uri f19645a = Uri.parse("content://com.luutinhit.launcherios.settings/favorites");

    public static Uri a(long j6) {
        return Uri.parse("content://com.luutinhit.launcherios.settings/favorites/" + j6);
    }
}

package com.google.android.gms.internal.ads;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;

/* renamed from: com.google.android.gms.internal.ads.et, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0621et {

    /* renamed from: a, reason: collision with root package name */
    public static final int f12063a;

    /* renamed from: b, reason: collision with root package name */
    public static final ClipData f12064b;

    static {
        int i6;
        if (Build.VERSION.SDK_INT > 22) {
            i6 = 67108864;
        } else {
            i6 = 0;
        }
        f12063a = i6;
        f12064b = ClipData.newIntent("", new Intent());
    }

    public static Intent a(int i6, Intent intent) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11 = true;
        if ((i6 & 88) == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        Ct.Q("Cannot set any dangerous parts of intent to be mutable.", z5);
        if ((i6 & 1) == 0 || b(0, 3)) {
            z6 = true;
        } else {
            z6 = false;
        }
        Ct.Q("Cannot use Intent.FILL_IN_ACTION unless the action is marked as mutable.", z6);
        if ((i6 & 2) == 0 || b(0, 5)) {
            z7 = true;
        } else {
            z7 = false;
        }
        Ct.Q("Cannot use Intent.FILL_IN_DATA unless the data is marked as mutable.", z7);
        if ((i6 & 4) == 0 || b(0, 9)) {
            z8 = true;
        } else {
            z8 = false;
        }
        Ct.Q("Cannot use Intent.FILL_IN_CATEGORIES unless the category is marked as mutable.", z8);
        if ((i6 & 128) == 0 || b(0, 17)) {
            z9 = true;
        } else {
            z9 = false;
        }
        Ct.Q("Cannot use Intent.FILL_IN_CLIP_DATA unless the clip data is marked as mutable.", z9);
        if (intent.getComponent() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Ct.Q("Must set component on Intent.", z10);
        if (b(0, 1)) {
            Ct.Q("Cannot set mutability flags if PendingIntent.FLAG_IMMUTABLE is set.", !b(i6, 67108864));
        } else {
            if (Build.VERSION.SDK_INT >= 23 && !b(i6, 67108864)) {
                z11 = false;
            }
            Ct.Q("Must set PendingIntent.FLAG_IMMUTABLE for SDK >= 23 if no parts of intent are mutable.", z11);
        }
        Intent intent2 = new Intent(intent);
        if (Build.VERSION.SDK_INT < 23 || !b(i6, 67108864)) {
            if (intent2.getPackage() == null) {
                intent2.setPackage(intent2.getComponent().getPackageName());
            }
            if (!b(0, 3) && intent2.getAction() == null) {
                intent2.setAction("");
            }
            if (!b(0, 9) && intent2.getCategories() == null) {
                intent2.addCategory("");
            }
            if (!b(0, 5) && intent2.getData() == null) {
                intent2.setDataAndType(Uri.EMPTY, "*/*");
            }
            if (!b(0, 17) && intent2.getClipData() == null) {
                intent2.setClipData(f12064b);
            }
        }
        return intent2;
    }

    public static boolean b(int i6, int i7) {
        return (i6 & i7) == i7;
    }
}

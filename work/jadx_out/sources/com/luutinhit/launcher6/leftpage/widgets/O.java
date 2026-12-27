package com.luutinhit.launcher6.leftpage.widgets;

import android.widget.LinearLayout;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;

/* loaded from: classes.dex */
public final /* synthetic */ class O implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String[] f18753k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SmoothButton f18754l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f18755m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ SmoothButton f18756n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutRound f18757o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f18758p;

    public /* synthetic */ O(String[] strArr, SmoothButton smoothButton, boolean z5, SmoothButton smoothButton2, LinearLayoutRound linearLayoutRound, LinearLayout linearLayout) {
        this.f18753k = strArr;
        this.f18754l = smoothButton;
        this.f18755m = z5;
        this.f18756n = smoothButton2;
        this.f18757o = linearLayoutRound;
        this.f18758p = linearLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        int i7 = 0;
        boolean equals = "checklist".equals(this.f18753k[0]);
        SmoothButton smoothButton = this.f18754l;
        boolean z5 = this.f18755m;
        com.bumptech.glide.d.Z(smoothButton, !equals, z5);
        com.bumptech.glide.d.Z(this.f18756n, equals, z5);
        if (equals) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        this.f18757o.setVisibility(i6);
        if (!equals) {
            i7 = 8;
        }
        this.f18758p.setVisibility(i7);
    }
}

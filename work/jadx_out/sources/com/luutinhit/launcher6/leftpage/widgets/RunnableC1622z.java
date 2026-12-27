package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.google.android.renderscript.R;
import java.util.ArrayList;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1622z implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18985k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ArrayList f18986l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String[] f18987m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Context f18988n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f18989o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f18990p;

    public /* synthetic */ RunnableC1622z(ArrayList arrayList, String[] strArr, Context context, int i6, boolean z5, int i7) {
        this.f18985k = i7;
        this.f18986l = arrayList;
        this.f18987m = strArr;
        this.f18988n = context;
        this.f18989o = i6;
        this.f18990p = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        int i7;
        int i8;
        int i9;
        switch (this.f18985k) {
            case 0:
                for (int i10 = 0; i10 < 6; i10++) {
                    String str = r.e[i10];
                    View view = (View) this.f18986l.get(i10);
                    boolean equals = str.equals(this.f18987m[0]);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    Context context = this.f18988n;
                    gradientDrawable.setColor(r.g(context, str));
                    boolean z5 = this.f18990p;
                    if (equals) {
                        int max = Math.max(4, this.f18989o / 9);
                        if (z5) {
                            i7 = R.color.smooth_dialog_accent_dark;
                        } else {
                            i7 = R.color.smooth_dialog_accent_light;
                        }
                        gradientDrawable.setStroke(max, android.support.v4.media.session.i.l(context, i7));
                    } else {
                        if (z5) {
                            i6 = 1157627903;
                        } else {
                            i6 = 855638016;
                        }
                        gradientDrawable.setStroke(2, i6);
                    }
                    view.setBackground(gradientDrawable);
                }
                return;
            default:
                for (int i11 = 0; i11 < 6; i11++) {
                    String str2 = r.g[i11];
                    View view2 = (View) this.f18986l.get(i11);
                    boolean equals2 = str2.equals(this.f18987m[0]);
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setShape(1);
                    Context context2 = this.f18988n;
                    gradientDrawable2.setColor(r.h(context2, str2));
                    boolean z6 = this.f18990p;
                    if (equals2) {
                        int max2 = Math.max(4, this.f18989o / 9);
                        if (z6) {
                            i9 = R.color.smooth_dialog_accent_dark;
                        } else {
                            i9 = R.color.smooth_dialog_accent_light;
                        }
                        gradientDrawable2.setStroke(max2, android.support.v4.media.session.i.l(context2, i9));
                    } else {
                        if (z6) {
                            i8 = 1157627903;
                        } else {
                            i8 = 855638016;
                        }
                        gradientDrawable2.setStroke(2, i8);
                    }
                    view2.setBackground(gradientDrawable2);
                }
                return;
        }
    }
}

package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import java.util.ArrayList;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1618v implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18967k = 1;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f18968l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f18969m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f18970n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f18971o;

    public /* synthetic */ RunnableC1618v(Context context, boolean z5, ArrayList arrayList, String[] strArr) {
        this.f18968l = context;
        this.f18969m = z5;
        this.f18970n = arrayList;
        this.f18971o = strArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Object obj = this.f18971o;
        Object obj2 = this.f18970n;
        Context context = this.f18968l;
        boolean z5 = this.f18969m;
        switch (this.f18967k) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                SmoothButton smoothButton = (SmoothButton) obj2;
                com.bumptech.glide.d.Z(smoothButton, zArr[0], z5);
                String string = context.getString(R.string.widget_countdown_repeat_yearly);
                if (zArr[0]) {
                    string = context.getString(R.string.smooth_dialog_choice_selected_format, string);
                }
                smoothButton.setText(string);
                return;
            default:
                if (z5) {
                    i6 = R.color.smooth_dialog_accent_dark;
                } else {
                    i6 = R.color.smooth_dialog_accent_light;
                }
                int l2 = android.support.v4.media.session.i.l(context, i6);
                if (z5) {
                    i7 = R.color.smooth_dialog_input_bg_dark;
                } else {
                    i7 = R.color.smooth_dialog_input_bg_light;
                }
                int l5 = android.support.v4.media.session.i.l(context, i7);
                if (z5) {
                    i8 = R.color.smooth_dialog_choice_selected_bg_dark;
                } else {
                    i8 = R.color.smooth_dialog_choice_selected_bg_light;
                }
                int l6 = android.support.v4.media.session.i.l(context, i8);
                if (z5) {
                    i9 = R.color.smooth_dialog_title_dark;
                } else {
                    i9 = R.color.smooth_dialog_title_light;
                }
                int l7 = android.support.v4.media.session.i.l(context, i9);
                for (int i12 = 0; i12 < 5; i12++) {
                    String str = r.f18951d[i12];
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ((ArrayList) obj2).get(i12);
                    boolean equals = str.equals(((String[]) obj)[0]);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    if (equals) {
                        i10 = l6;
                    } else {
                        i10 = l5;
                    }
                    gradientDrawable.setColor(i10);
                    appCompatImageView.setBackground(gradientDrawable);
                    if (equals) {
                        i11 = l2;
                    } else {
                        i11 = l7;
                    }
                    appCompatImageView.setColorFilter(i11);
                }
                return;
        }
    }

    public /* synthetic */ RunnableC1618v(SmoothButton smoothButton, boolean[] zArr, boolean z5, Context context) {
        this.f18970n = smoothButton;
        this.f18971o = zArr;
        this.f18969m = z5;
        this.f18968l = context;
    }
}

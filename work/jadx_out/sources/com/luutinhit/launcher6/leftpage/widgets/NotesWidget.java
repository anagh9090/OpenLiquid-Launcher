package com.luutinhit.launcher6.leftpage.widgets;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class NotesWidget extends D3.d implements w3.X {

    /* renamed from: r1, reason: collision with root package name */
    public static final int[] f18737r1 = {R.id.notes_check_row_0, R.id.notes_check_row_1, R.id.notes_check_row_2, R.id.notes_check_row_3};

    /* renamed from: s1, reason: collision with root package name */
    public static final int[] f18738s1 = {R.id.notes_check_icon_0, R.id.notes_check_icon_1, R.id.notes_check_icon_2, R.id.notes_check_icon_3};

    /* renamed from: t1, reason: collision with root package name */
    public static final int[] f18739t1 = {R.id.notes_check_text_0, R.id.notes_check_text_1, R.id.notes_check_text_2, R.id.notes_check_text_3};

    /* renamed from: b1, reason: collision with root package name */
    public final int f18740b1;

    /* renamed from: c1, reason: collision with root package name */
    public final int f18741c1;

    /* renamed from: d1, reason: collision with root package name */
    public final int f18742d1;

    /* renamed from: e1, reason: collision with root package name */
    public boolean f18743e1;

    /* renamed from: f1, reason: collision with root package name */
    public boolean f18744f1;

    /* renamed from: g1, reason: collision with root package name */
    public final LinearLayoutRound f18745g1;
    public final AppCompatImageView h1;

    /* renamed from: i1, reason: collision with root package name */
    public final TextViewCustomFont f18746i1;
    public final TextViewCustomFont j1;

    /* renamed from: k1, reason: collision with root package name */
    public final View f18747k1;

    /* renamed from: l1, reason: collision with root package name */
    public final View[] f18748l1;
    public final AppCompatImageView[] m1;

    /* renamed from: n1, reason: collision with root package name */
    public final TextViewCustomFont[] f18749n1;

    /* renamed from: o1, reason: collision with root package name */
    public V f18750o1;

    /* renamed from: p1, reason: collision with root package name */
    public View.OnClickListener f18751p1;

    /* renamed from: q1, reason: collision with root package name */
    public final C3.b f18752q1;

    public NotesWidget(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6);
        int i8;
        int i9;
        this.f18752q1 = new C3.b(10, this);
        this.f18740b1 = i7;
        if (i7 == 2) {
            i8 = 4;
        } else {
            i8 = 3;
        }
        this.f18741c1 = i8;
        this.f18748l1 = new View[i8];
        this.m1 = new AppCompatImageView[i8];
        this.f18749n1 = new TextViewCustomFont[i8];
        this.f18742d1 = getDefaultWidgetPadding();
        this.f18743e1 = o0();
        if (i7 == 2) {
            i9 = R.layout.notes_widget_4x2;
        } else {
            i9 = R.layout.notes_widget_2x2;
        }
        LayoutInflater.from(context).inflate(i9, (ViewGroup) this, true);
        this.f18745g1 = (LinearLayoutRound) findViewById(R.id.notes_widget_content);
        this.h1 = (AppCompatImageView) findViewById(R.id.notes_icon);
        this.f18746i1 = (TextViewCustomFont) findViewById(R.id.notes_title);
        this.j1 = (TextViewCustomFont) findViewById(R.id.notes_body);
        this.f18747k1 = findViewById(R.id.notes_checklist_container);
        for (int i10 = 0; i10 < this.f18741c1; i10++) {
            View findViewById = findViewById(f18737r1[i10]);
            View[] viewArr = this.f18748l1;
            viewArr[i10] = findViewById;
            this.m1[i10] = (AppCompatImageView) findViewById(f18738s1[i10]);
            this.f18749n1[i10] = (TextViewCustomFont) findViewById(f18739t1[i10]);
            View view = viewArr[i10];
            if (view != null) {
                view.setOnClickListener(new D3.g(i10, 3, this));
            }
        }
        C3.b bVar = this.f18752q1;
        super.setOnClickListener(bVar);
        LinearLayoutRound linearLayoutRound = this.f18745g1;
        if (linearLayoutRound != null) {
            linearLayoutRound.setOnClickListener(bVar);
        }
        K0();
    }

    @Override // D3.d
    public final void C0() {
        if (!q0()) {
            if (this.f18750o1 != null && Launcher.isUseLiquidGlass && w3.M.u() == 3 && !"glass".equals(this.f18750o1.e)) {
                V v5 = this.f18750o1;
                this.f18750o1 = new V(v5.f18794a, v5.f18795b, v5.f18796c, v5.f18797d, "glass");
                W.d(getContext(), getWidgetId(), this.f18750o1);
            }
            V v6 = this.f18750o1;
            if (v6 != null) {
                I0(v6);
            }
            L();
            if (B()) {
                G();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void I0(V v5) {
        char c6;
        int i6;
        int l2;
        int h6;
        int i7;
        int i8;
        int i9;
        int l5;
        int i10;
        int i11;
        int i12;
        int i13;
        LinearLayoutRound linearLayoutRound = this.f18745g1;
        if (linearLayoutRound != null) {
            float x02 = x0(this.f18740b1, linearLayoutRound, false, this.f18742d1);
            m0(L0());
            boolean o02 = o0();
            boolean B5 = B();
            this.f18744f1 = B5;
            boolean z5 = true;
            int i14 = -1;
            if ("glass".equals(v5.e)) {
                D3.d.l0(this.f18745g1, B5, o02, x02);
                if (B5 || o02) {
                    z5 = false;
                }
                h6 = android.support.v4.media.session.i.l(getContext(), R.color.widget_notes_yellow_accent);
            } else {
                String str = v5.e;
                switch (str.hashCode()) {
                    case -734239628:
                        if (str.equals("yellow")) {
                            c6 = 4;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3027034:
                        if (str.equals("blue")) {
                            c6 = 0;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3075958:
                        if (str.equals("dark")) {
                            c6 = 3;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3441014:
                        if (str.equals("pink")) {
                            c6 = 2;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 98619139:
                        if (str.equals("green")) {
                            c6 = 1;
                            break;
                        }
                        c6 = 65535;
                        break;
                    default:
                        c6 = 65535;
                        break;
                }
                if (c6 != 0) {
                    if (c6 != 1) {
                        if (c6 != 2) {
                            if (c6 != 3) {
                                Context context = getContext();
                                if (o02) {
                                    i9 = R.color.widget_notes_yellow_bg_dark;
                                } else {
                                    i9 = R.color.widget_notes_yellow_bg;
                                }
                                l2 = android.support.v4.media.session.i.l(context, i9);
                            } else {
                                l2 = android.support.v4.media.session.i.l(getContext(), R.color.widget_notes_dark_bg);
                            }
                        } else {
                            Context context2 = getContext();
                            if (o02) {
                                i8 = R.color.widget_notes_pink_bg_dark;
                            } else {
                                i8 = R.color.widget_notes_pink_bg;
                            }
                            l2 = android.support.v4.media.session.i.l(context2, i8);
                        }
                    } else {
                        Context context3 = getContext();
                        if (o02) {
                            i7 = R.color.widget_notes_green_bg_dark;
                        } else {
                            i7 = R.color.widget_notes_green_bg;
                        }
                        l2 = android.support.v4.media.session.i.l(context3, i7);
                    }
                } else {
                    Context context4 = getContext();
                    if (o02) {
                        i6 = R.color.widget_notes_blue_bg_dark;
                    } else {
                        i6 = R.color.widget_notes_blue_bg;
                    }
                    l2 = android.support.v4.media.session.i.l(context4, i6);
                }
                this.f18745g1.setBackgroundColor(l2);
                if (this.f18745g1.getElevation() != x02) {
                    this.f18745g1.setElevation(x02);
                }
                if (!this.f18745g1.getClipToOutline()) {
                    this.f18745g1.setClipToOutline(true);
                }
                this.f18745g1.setGlassEdgeEnabled(Launcher.isUseLiquidGlass);
                this.f18745g1.f18125B = false;
                if (o02 || "dark".equals(v5.e)) {
                    z5 = false;
                }
                h6 = r.h(getContext(), v5.e);
            }
            if (z5) {
                i14 = android.support.v4.media.session.i.l(getContext(), R.color.widget_notes_text_dark);
            }
            if (z5) {
                l5 = android.support.v4.media.session.i.l(getContext(), R.color.widget_notes_secondary_light);
            } else {
                l5 = android.support.v4.media.session.i.l(getContext(), R.color.widget_music_subtitle_dark);
            }
            Context context5 = getContext();
            if (z5) {
                i10 = R.color.widget_notes_checked_text_light;
            } else {
                i10 = R.color.widget_notes_checked_text_dark;
            }
            int l6 = android.support.v4.media.session.i.l(context5, i10);
            AppCompatImageView appCompatImageView = this.h1;
            if (appCompatImageView != null) {
                android.support.v4.media.session.i.H(appCompatImageView, ColorStateList.valueOf(h6));
            }
            TextViewCustomFont textViewCustomFont = this.f18746i1;
            if (textViewCustomFont != null) {
                textViewCustomFont.setText(v5.f18795b);
                this.f18746i1.setTextColor(i14);
            }
            if ("checklist".equals(v5.f18794a)) {
                TextViewCustomFont textViewCustomFont2 = this.j1;
                if (textViewCustomFont2 != null) {
                    textViewCustomFont2.setVisibility(8);
                }
                View view = this.f18747k1;
                if (view != null) {
                    view.setVisibility(0);
                }
                for (int i15 = 0; i15 < this.f18741c1; i15++) {
                    if (this.f18748l1[i15] != null) {
                        if (i15 < v5.f18797d.size()) {
                            U u4 = (U) v5.f18797d.get(i15);
                            this.f18748l1[i15].setVisibility(0);
                            AppCompatImageView appCompatImageView2 = this.m1[i15];
                            if (appCompatImageView2 != null) {
                                if (u4.f18793b) {
                                    i12 = R.drawable.ic_widget_check;
                                } else {
                                    i12 = R.drawable.ic_widget_note;
                                }
                                appCompatImageView2.setImageResource(i12);
                                AppCompatImageView appCompatImageView3 = this.m1[i15];
                                if (u4.f18793b) {
                                    i13 = h6;
                                } else {
                                    i13 = l5;
                                }
                                android.support.v4.media.session.i.H(appCompatImageView3, ColorStateList.valueOf(i13));
                            }
                            TextViewCustomFont textViewCustomFont3 = this.f18749n1[i15];
                            if (textViewCustomFont3 != null) {
                                textViewCustomFont3.setText(u4.f18792a);
                                TextViewCustomFont textViewCustomFont4 = this.f18749n1[i15];
                                if (u4.f18793b) {
                                    i11 = l6;
                                } else {
                                    i11 = i14;
                                }
                                textViewCustomFont4.setTextColor(i11);
                                int paintFlags = this.f18749n1[i15].getPaintFlags();
                                if (u4.f18793b) {
                                    this.f18749n1[i15].setPaintFlags(paintFlags | 16);
                                } else {
                                    this.f18749n1[i15].setPaintFlags(paintFlags & (-17));
                                }
                            }
                        } else {
                            this.f18748l1[i15].setVisibility(8);
                        }
                    }
                }
                return;
            }
            View view2 = this.f18747k1;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            TextViewCustomFont textViewCustomFont5 = this.j1;
            if (textViewCustomFont5 != null) {
                textViewCustomFont5.setVisibility(0);
                this.j1.setText(v5.f18796c);
                this.j1.setTextColor(l5);
            }
        }
    }

    public final void J0() {
        Activity activity;
        Dialog dialog;
        int i6;
        if (q0()) {
            View.OnClickListener onClickListener = this.f18751p1;
            if (onClickListener != null) {
                onClickListener.onClick(this);
                return;
            }
            return;
        }
        Launcher l2 = w3.j0.l(getContext());
        if (l2 == null || !l2.isShaking()) {
            final int widgetId = getWidgetId();
            final Context context = getContext();
            final B3.l lVar = new B3.l(14, this);
            Context context2 = context;
            while (true) {
                if (context2 instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context2;
                    if (context2 instanceof Activity) {
                        activity = (Activity) context2;
                        break;
                    }
                    context2 = contextWrapper.getBaseContext();
                } else {
                    activity = null;
                    break;
                }
            }
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                WeakReference weakReference = r.f18953h;
                if (weakReference != null) {
                    dialog = (Dialog) weakReference.get();
                } else {
                    dialog = null;
                }
                if (dialog != null && dialog.isShowing()) {
                    try {
                        dialog.dismiss();
                    } catch (Throwable unused) {
                    }
                }
                r.f18953h = null;
                final boolean F4 = com.bumptech.glide.d.F(context);
                V c6 = W.c(context, widgetId);
                View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_notes_widget_editor, (ViewGroup) null, false);
                LinearLayoutRound linearLayoutRound = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
                TextViewCustomFont textViewCustomFont = (TextViewCustomFont) inflate.findViewById(R.id.dialog_title);
                SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.btn_mode_note);
                SmoothButton smoothButton2 = (SmoothButton) inflate.findViewById(R.id.btn_mode_checklist);
                LinearLayoutRound linearLayoutRound2 = (LinearLayoutRound) inflate.findViewById(R.id.notes_title_input_box);
                AppCompatEditText appCompatEditText = (AppCompatEditText) inflate.findViewById(R.id.notes_input_title);
                LinearLayoutRound linearLayoutRound3 = (LinearLayoutRound) inflate.findViewById(R.id.notes_body_input_box);
                final AppCompatEditText appCompatEditText2 = (AppCompatEditText) inflate.findViewById(R.id.notes_input_body);
                LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.notes_checklist_section);
                final LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R.id.notes_checklist_rows_container);
                final SmoothButton smoothButton3 = (SmoothButton) inflate.findViewById(R.id.btn_add_checklist_item);
                TextViewCustomFont textViewCustomFont2 = (TextViewCustomFont) inflate.findViewById(R.id.notes_theme_label);
                LinearLayout linearLayout3 = (LinearLayout) inflate.findViewById(R.id.notes_theme_chips_row);
                SmoothButton smoothButton4 = (SmoothButton) inflate.findViewById(R.id.btn_cancel);
                SmoothButton smoothButton5 = (SmoothButton) inflate.findViewById(R.id.btn_confirm);
                com.bumptech.glide.d.a0(linearLayoutRound, F4);
                com.bumptech.glide.d.f0(textViewCustomFont, F4);
                com.bumptech.glide.d.c0(textViewCustomFont2, F4);
                com.bumptech.glide.d.b0(linearLayoutRound2, appCompatEditText, F4);
                com.bumptech.glide.d.b0(linearLayoutRound3, appCompatEditText2, F4);
                com.bumptech.glide.d.Z(smoothButton3, true, F4);
                com.bumptech.glide.d.X(smoothButton4, F4);
                com.bumptech.glide.d.d0(smoothButton5, F4);
                appCompatEditText.setText(c6.f18795b);
                appCompatEditText2.setText(c6.f18796c);
                final String[] strArr = {c6.f18794a};
                final String[] strArr2 = {c6.e};
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                final O o5 = new O(strArr, smoothButton, F4, smoothButton2, linearLayoutRound3, linearLayout);
                o5.run();
                final int i7 = 0;
                smoothButton.setOnClickListener(new View.OnClickListener() { // from class: com.luutinhit.launcher6.leftpage.widgets.P
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i7) {
                            case 0:
                                strArr[0] = "note";
                                o5.run();
                                return;
                            default:
                                strArr[0] = "checklist";
                                o5.run();
                                return;
                        }
                    }
                });
                final int i8 = 1;
                smoothButton2.setOnClickListener(new View.OnClickListener() { // from class: com.luutinhit.launcher6.leftpage.widgets.P
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i8) {
                            case 0:
                                strArr[0] = "note";
                                o5.run();
                                return;
                            default:
                                strArr[0] = "checklist";
                                o5.run();
                                return;
                        }
                    }
                });
                ArrayList arrayList3 = c6.f18797d;
                int size = arrayList3.size();
                int i9 = 0;
                while (i9 < size) {
                    U u4 = (U) arrayList3.get(i9);
                    SmoothButton smoothButton6 = smoothButton5;
                    AppCompatEditText appCompatEditText3 = appCompatEditText;
                    boolean z5 = F4;
                    r.a(context, linearLayout2, arrayList, arrayList2, u4.f18792a, u4.f18793b, z5);
                    F4 = z5;
                    appCompatEditText = appCompatEditText3;
                    arrayList3 = arrayList3;
                    i9++;
                    smoothButton5 = smoothButton6;
                }
                SmoothButton smoothButton7 = smoothButton5;
                final AppCompatEditText appCompatEditText4 = appCompatEditText;
                if (arrayList.size() < 6) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                smoothButton3.setVisibility(i6);
                View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.luutinhit.launcher6.leftpage.widgets.Q
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i10;
                        ArrayList arrayList4 = arrayList;
                        if (arrayList4.size() >= 6) {
                            return;
                        }
                        r.a(context, linearLayout2, arrayList4, arrayList2, "", false, F4);
                        if (arrayList4.size() < 6) {
                            i10 = 0;
                        } else {
                            i10 = 8;
                        }
                        smoothButton3.setVisibility(i10);
                    }
                };
                Context context3 = context;
                smoothButton3.setOnClickListener(onClickListener2);
                linearLayout3.removeAllViews();
                int dimensionPixelSize = context3.getResources().getDimensionPixelSize(R.dimen.widget_notes_chip_size);
                ArrayList arrayList4 = new ArrayList(6);
                RunnableC1622z runnableC1622z = new RunnableC1622z(arrayList4, strArr2, context3, dimensionPixelSize, F4, 1);
                String[] strArr3 = r.g;
                int i10 = 0;
                for (int i11 = 6; i10 < i11; i11 = 6) {
                    String str = strArr3[i10];
                    View view = new View(context3);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                    layoutParams.setMarginEnd(Math.max(8, dimensionPixelSize / 3));
                    view.setLayoutParams(layoutParams);
                    view.setContentDescription(str);
                    view.setOnClickListener(new I3.q(strArr2, str, runnableC1622z, 4));
                    arrayList4.add(view);
                    linearLayout3.addView(view);
                    i10++;
                    context3 = context3;
                    dimensionPixelSize = dimensionPixelSize;
                }
                final Context context4 = context3;
                runnableC1622z.run();
                final Dialog dialog2 = new Dialog(activity);
                dialog2.requestWindowFeature(1);
                dialog2.setContentView(inflate);
                dialog2.setCancelable(true);
                dialog2.setCanceledOnTouchOutside(true);
                dialog2.setOnDismissListener(new DialogInterfaceOnDismissListenerC1619w(appCompatEditText4, 1));
                smoothButton4.setOnClickListener(new ViewOnClickListenerC1620x(dialog2, 1));
                smoothButton7.setOnClickListener(new View.OnClickListener() { // from class: com.luutinhit.launcher6.leftpage.widgets.S
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        String str2;
                        String str3;
                        String str4;
                        boolean z6;
                        AppCompatEditText appCompatEditText5 = AppCompatEditText.this;
                        if (appCompatEditText5.getText() == null) {
                            str2 = "";
                        } else {
                            str2 = appCompatEditText5.getText().toString().trim();
                        }
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        Context context5 = context4;
                        if (isEmpty) {
                            str2 = context5.getString(R.string.widget_notes_default_title);
                        }
                        String str5 = str2;
                        AppCompatEditText appCompatEditText6 = appCompatEditText2;
                        if (appCompatEditText6.getText() == null) {
                            str3 = "";
                        } else {
                            str3 = appCompatEditText6.getText().toString().trim();
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int i12 = 0;
                        while (true) {
                            ArrayList arrayList6 = arrayList;
                            if (i12 >= arrayList6.size()) {
                                break;
                            }
                            Editable text = ((AppCompatEditText) arrayList6.get(i12)).getText();
                            if (text == null) {
                                str4 = "";
                            } else {
                                str4 = text.toString().trim();
                            }
                            if (!TextUtils.isEmpty(str4)) {
                                ArrayList arrayList7 = arrayList2;
                                if (i12 < arrayList7.size() && ((Boolean) arrayList7.get(i12)).booleanValue()) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                arrayList5.add(new U(str4, z6));
                            }
                            i12++;
                        }
                        if (arrayList5.isEmpty()) {
                            arrayList5.addAll(W.a(context5).f18797d);
                        }
                        W.d(context5, widgetId, new V(strArr[0], str5, str3, arrayList5, strArr2[0]));
                        dialog2.dismiss();
                        lVar.run();
                    }
                });
                com.bumptech.glide.d.b(dialog2, context4, false);
                r.f18953h = new WeakReference(dialog2);
                dialog2.show();
            }
        }
    }

    public final void K0() {
        int widgetId;
        if (q0()) {
            widgetId = -1;
        } else {
            widgetId = getWidgetId();
        }
        this.f18750o1 = W.c(getContext(), widgetId);
        m0(L0());
        I0(this.f18750o1);
    }

    public final boolean L0() {
        V v5;
        if (Launcher.isUseLiquidGlass && (v5 = this.f18750o1) != null && "glass".equals(v5.e)) {
            return true;
        }
        return false;
    }

    @Override // w3.X
    public final void b(boolean z5) {
        this.f18743e1 = z5;
        V v5 = this.f18750o1;
        if (v5 != null) {
            I0(v5);
        }
    }

    @Override // D3.d
    public View getGlassCardView() {
        return this.f18745g1;
    }

    @Override // D3.y
    public final void j0(boolean z5) {
        boolean o02 = o0();
        m0(L0());
        boolean B5 = B();
        if (this.f18743e1 != o02 || this.f18744f1 != B5) {
            this.f18743e1 = o02;
            V v5 = this.f18750o1;
            if (v5 != null) {
                I0(v5);
            }
        }
        if (B5) {
            b0();
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w0(this);
        F0();
        K0();
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        D0(this);
        super.onDetachedFromWindow();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        V v5;
        super.onLayout(z5, i6, i7, i8, i9);
        if (B0(L0(), this.f18744f1) && (v5 = this.f18750o1) != null) {
            I0(v5);
            G();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        s0(this.f18740b1, i6, i7);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f18751p1 = onClickListener;
        super.setOnClickListener(this.f18752q1);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ViewOnLongClickListenerC1598a viewOnLongClickListenerC1598a;
        super.setOnLongClickListener(onLongClickListener);
        if (onLongClickListener != null) {
            viewOnLongClickListenerC1598a = new ViewOnLongClickListenerC1598a(this, onLongClickListener, 7);
        } else {
            viewOnLongClickListenerC1598a = null;
        }
        LinearLayoutRound linearLayoutRound = this.f18745g1;
        if (linearLayoutRound != null) {
            linearLayoutRound.setOnLongClickListener(viewOnLongClickListenerC1598a);
        }
        for (View view : this.f18748l1) {
            if (view != null) {
                view.setOnLongClickListener(viewOnLongClickListenerC1598a);
            }
        }
    }

    @Override // D3.d
    public final void v0(boolean z5) {
        if (!z5 && this.f18750o1 != null) {
            return;
        }
        K0();
    }
}

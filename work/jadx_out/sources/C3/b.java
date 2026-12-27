package C3;

import B3.l;
import B3.w;
import D3.q;
import D3.s;
import E3.h;
import M3.j;
import P3.n;
import Q3.g;
import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.provider.CalendarContract;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.appslibrary.y;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsAppStyle;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsList;
import com.luutinhit.launcher6.leftpage.widgets.AnalogClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget;
import com.luutinhit.launcher6.leftpage.widgets.C;
import com.luutinhit.launcher6.leftpage.widgets.C1605h;
import com.luutinhit.launcher6.leftpage.widgets.C1606i;
import com.luutinhit.launcher6.leftpage.widgets.CountdownWidget;
import com.luutinhit.launcher6.leftpage.widgets.D;
import com.luutinhit.launcher6.leftpage.widgets.DialogInterfaceOnDismissListenerC1619w;
import com.luutinhit.launcher6.leftpage.widgets.DigitalClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.NotesWidget;
import com.luutinhit.launcher6.leftpage.widgets.PhotoWidget;
import com.luutinhit.launcher6.leftpage.widgets.RunnableC1618v;
import com.luutinhit.launcher6.leftpage.widgets.RunnableC1622z;
import com.luutinhit.launcher6.leftpage.widgets.ViewOnClickListenerC1620x;
import com.luutinhit.launcher6.leftpage.widgets.r;
import com.luutinhit.launcher6.util.InfoProvided;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcher6.widget.view.SlidingUpWidgetsCellAppStyle;
import com.luutinhit.launcherios.customsettings.SettingsView;
import i3.C1831e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import o3.ViewOnClickListenerC1988d;
import w3.d0;
import w3.j0;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f741k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f742l;

    public /* synthetic */ b(int i6, Object obj) {
        this.f741k = i6;
        this.f742l = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x0465 A[Catch: all -> 0x045e, TryCatch #6 {all -> 0x045e, blocks: (B:147:0x0414, B:149:0x041a, B:151:0x041e, B:153:0x0424, B:155:0x0443, B:157:0x0449, B:159:0x0453, B:164:0x0465, B:166:0x0469, B:168:0x0473, B:170:0x046d, B:171:0x047c, B:174:0x0480), top: B:146:0x0414 }] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Spinner spinner;
        float f6;
        boolean z5;
        int intValue;
        String str;
        ComponentName unflattenFromString;
        boolean z6;
        Context l2;
        Activity activity;
        Dialog dialog;
        int widgetId;
        int i6;
        Activity activity2 = null;
        A3.e eVar = A3.e.f100l;
        Object obj = this.f742l;
        switch (this.f741k) {
            case 0:
                c cVar = (c) obj;
                d dVar = cVar.f746H;
                try {
                    List list = dVar.f750q;
                    if (list != null) {
                        int i7 = ((a) list.get(cVar.h())).f737a;
                        Intent intent = new Intent("android.intent.action.VIEW");
                        Uri.Builder buildUpon = CalendarContract.Events.CONTENT_URI.buildUpon();
                        buildUpon.appendPath(Long.toString(i7));
                        intent.setData(buildUpon.build());
                        intent.setFlags(268435456);
                        dVar.f748o.startActivity(intent);
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    Context context = dVar.f748o;
                    Toast.makeText(context, context.getString(R.string.application_not_found), 1).show();
                    return;
                }
            case 1:
                s sVar = (s) obj;
                if (sVar.f997m != null && (spinner = sVar.f962B) != null) {
                    int selectedItemPosition = spinner.getSelectedItemPosition();
                    q qVar = (q) sVar.f983W.get(Math.max(0, Math.min(selectedItemPosition, r1.size() - 1)));
                    SharedPreferences.Editor edit = e5.b.x(sVar.f997m).edit();
                    edit.putString("digital_clock_city_code_" + sVar.f1006t, qVar.f945a);
                    edit.putString("digital_clock_timezone_id_" + sVar.f1006t, qVar.f947c);
                    edit.putInt("digital_clock_color_theme_" + sVar.f1006t, sVar.f963C);
                    edit.apply();
                    View view2 = sVar.f999n;
                    if (view2 instanceof DigitalClockWidget_2x2) {
                        ((DigitalClockWidget_2x2) view2).L0(sVar.f1006t);
                    } else if (view2 instanceof AnalogClockWidget_2x2) {
                        ((AnalogClockWidget_2x2) view2).L0(sVar.f1006t);
                    } else if (view2 instanceof C1553a2) {
                        C1553a2 c1553a2 = (C1553a2) view2;
                        DigitalClockWidget_2x2 i8 = s.i(c1553a2);
                        if (i8 != null) {
                            i8.L0(sVar.f1006t);
                        }
                        AnalogClockWidget_2x2 h6 = s.h(c1553a2);
                        if (h6 != null) {
                            h6.L0(sVar.f1006t);
                        }
                        c1553a2.invalidate();
                    } else if (view2 != null) {
                        view2.invalidate();
                    }
                    if (sVar.f1005s) {
                        AnalogClockWidget_2x2 analogClockWidget_2x2 = sVar.f961A;
                        if (analogClockWidget_2x2 != null) {
                            AnalogClockWidget_2x2 analogClockWidget_2x22 = sVar.f1002p;
                            if (analogClockWidget_2x22 != null) {
                                analogClockWidget_2x2.J0(analogClockWidget_2x22);
                            } else {
                                AnalogClockWidget_2x2 analogClockWidget_2x23 = sVar.f1011y;
                                if (analogClockWidget_2x23 != null) {
                                    analogClockWidget_2x2.J0(analogClockWidget_2x23);
                                }
                            }
                        }
                    } else {
                        DigitalClockWidget_2x2 digitalClockWidget_2x2 = sVar.f1012z;
                        if (digitalClockWidget_2x2 != null) {
                            DigitalClockWidget_2x2 digitalClockWidget_2x22 = sVar.f1001o;
                            if (digitalClockWidget_2x22 != null) {
                                digitalClockWidget_2x2.J0(digitalClockWidget_2x22);
                            } else {
                                DigitalClockWidget_2x2 digitalClockWidget_2x23 = sVar.f1010x;
                                if (digitalClockWidget_2x23 != null) {
                                    digitalClockWidget_2x2.J0(digitalClockWidget_2x23);
                                }
                            }
                        }
                    }
                    sVar.g();
                    return;
                }
                return;
            case 2:
                int i9 = SlidingUpWidgetsCellAppStyle.f0;
                ((SlidingUpWidgetsCellAppStyle) obj).setPanelState(eVar);
                return;
            case 3:
                ((SettingsView) obj).f20173h0.dismiss();
                return;
            case 4:
                L3.a aVar = ((j) obj).f2155F.f2161s;
                if (aVar != null) {
                    aVar.r(view);
                    return;
                }
                return;
            case 5:
                Q3.e eVar2 = (Q3.e) obj;
                if (eVar2.f2751s) {
                    n nVar = eVar2.f2736b;
                    if (nVar.f2582u == 0) {
                        boolean z7 = nVar.f2587z;
                        boolean z8 = !z7;
                        if (z7 != z8) {
                            nVar.f2587z = z8;
                            nVar.f(4);
                        }
                        eVar2.d(z8);
                        if (!z7) {
                            f6 = 0.55f;
                        } else {
                            f6 = 1.0f;
                        }
                        eVar2.f2750r.setAlpha(f6);
                        eVar2.e(nVar, true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                g gVar = (g) obj;
                n nVar2 = gVar.f2762b;
                if (nVar2.f2578q) {
                    boolean z9 = nVar2.f2580s;
                    boolean z10 = !z9;
                    if (z9 != z10) {
                        nVar2.f2580s = z10;
                        nVar2.f2565b = "";
                        nVar2.f(2);
                    }
                    gVar.c(z10);
                    gVar.d(nVar2.f2578q, z10);
                    return;
                }
                return;
            case 7:
                com.luutinhit.launcher6.appslibrary.n nVar3 = (com.luutinhit.launcher6.appslibrary.n) obj;
                if (nVar3.f17745v) {
                    nVar3.transitionToStart();
                    return;
                } else {
                    nVar3.transitionToEnd();
                    return;
                }
            case 8:
                C1606i c1606i = (C1606i) obj;
                Context context2 = c1606i.getContext();
                Handler handler = AppSuggestionsWidget.f18478l1;
                AppSuggestionsWidget appSuggestionsWidget = c1606i.f18878n;
                if (appSuggestionsWidget.q0()) {
                    appSuggestionsWidget.performClick();
                    return;
                }
                Context context3 = appSuggestionsWidget.getContext();
                if ((context3 instanceof Launcher) && ((Launcher) context3).isShaking()) {
                    z5 = true;
                } else {
                    ViewParent parent = appSuggestionsWidget.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof ViewOnClickListenerC1988d) {
                                z5 = ((ViewOnClickListenerC1988d) parent).f23322C;
                            } else {
                                parent = parent.getParent();
                            }
                        } else {
                            z5 = false;
                        }
                    }
                }
                if (!z5) {
                    Object tag = view.getTag();
                    if ((tag instanceof Integer) && (intValue = ((Integer) tag).intValue()) >= 0 && intValue < c1606i.f18877m) {
                        try {
                            h hVar = c1606i.f18880p[intValue];
                            if (hVar != null && (str = hVar.f1125c) != null && (unflattenFromString = ComponentName.unflattenFromString(str)) != null) {
                                HashSet hashSet = new HashSet(Arrays.asList(TextUtils.split(e5.b.x(context2).getString("list_protected_apps", ""), "‚‗‚")));
                                if (hashSet.isEmpty() || (!hashSet.contains(str) && !hashSet.contains(unflattenFromString.getPackageName()) && !hashSet.contains(unflattenFromString.flattenToShortString()))) {
                                    z6 = false;
                                    if (z6) {
                                        if (context2 instanceof Activity) {
                                            l2 = (Activity) context2;
                                        } else {
                                            l2 = j0.l(context2);
                                        }
                                        if (l2 != null) {
                                            y.f(l2, new C1605h(context2, view, hVar, unflattenFromString));
                                            return;
                                        }
                                    }
                                    C1606i.a(context2, view, hVar, unflattenFromString);
                                    return;
                                }
                                z6 = true;
                                if (z6) {
                                }
                                C1606i.a(context2, view, hVar, unflattenFromString);
                                return;
                            }
                            Intent intent2 = new Intent("android.intent.action.DIAL");
                            intent2.setFlags(268435456);
                            context2.startActivity(intent2);
                            return;
                        } catch (Throwable th) {
                            th.getMessage();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 9:
                int i10 = CountdownWidget.f18596r1;
                CountdownWidget countdownWidget = (CountdownWidget) obj;
                if (countdownWidget.q0()) {
                    View.OnClickListener onClickListener = countdownWidget.f18607o1;
                    if (onClickListener != null) {
                        onClickListener.onClick(countdownWidget);
                        return;
                    }
                    return;
                }
                Launcher l5 = j0.l(countdownWidget.getContext());
                if (l5 == null || !l5.isShaking()) {
                    final Context context4 = countdownWidget.getContext();
                    final int widgetId2 = countdownWidget.getWidgetId();
                    final l lVar = new l(12, countdownWidget);
                    Context context5 = context4;
                    while (true) {
                        if (context5 instanceof ContextWrapper) {
                            ContextWrapper contextWrapper = (ContextWrapper) context5;
                            if (context5 instanceof Activity) {
                                activity = (Activity) context5;
                            } else {
                                context5 = contextWrapper.getBaseContext();
                            }
                        } else {
                            activity = null;
                        }
                    }
                    if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                        WeakReference weakReference = r.f18952f;
                        if (weakReference != null) {
                            dialog = (Dialog) weakReference.get();
                        } else {
                            dialog = null;
                        }
                        if (dialog != null && dialog.isShowing()) {
                            try {
                                dialog.dismiss();
                            } catch (Throwable unused2) {
                            }
                        }
                        r.f18952f = null;
                        boolean F4 = com.bumptech.glide.d.F(context4);
                        C e = D.e(context4, widgetId2);
                        View inflate = LayoutInflater.from(context4).inflate(R.layout.dialog_countdown_widget_editor, (ViewGroup) null, false);
                        LinearLayoutRound linearLayoutRound = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
                        TextViewCustomFont textViewCustomFont = (TextViewCustomFont) inflate.findViewById(R.id.dialog_title);
                        LinearLayoutRound linearLayoutRound2 = (LinearLayoutRound) inflate.findViewById(R.id.countdown_name_input_box);
                        final AppCompatEditText appCompatEditText = (AppCompatEditText) inflate.findViewById(R.id.countdown_input_name);
                        TextViewCustomFont textViewCustomFont2 = (TextViewCustomFont) inflate.findViewById(R.id.countdown_date_label);
                        SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.btn_pick_date);
                        SmoothButton smoothButton2 = (SmoothButton) inflate.findViewById(R.id.btn_repeat_yearly);
                        TextViewCustomFont textViewCustomFont3 = (TextViewCustomFont) inflate.findViewById(R.id.countdown_icon_label);
                        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.countdown_icon_chips_row);
                        TextViewCustomFont textViewCustomFont4 = (TextViewCustomFont) inflate.findViewById(R.id.countdown_theme_label);
                        LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R.id.countdown_theme_chips_row);
                        SmoothButton smoothButton3 = (SmoothButton) inflate.findViewById(R.id.btn_cancel);
                        SmoothButton smoothButton4 = (SmoothButton) inflate.findViewById(R.id.btn_confirm);
                        com.bumptech.glide.d.a0(linearLayoutRound, F4);
                        com.bumptech.glide.d.f0(textViewCustomFont, F4);
                        com.bumptech.glide.d.c0(textViewCustomFont2, F4);
                        com.bumptech.glide.d.c0(textViewCustomFont3, F4);
                        com.bumptech.glide.d.c0(textViewCustomFont4, F4);
                        com.bumptech.glide.d.b0(linearLayoutRound2, appCompatEditText, F4);
                        com.bumptech.glide.d.Z(smoothButton, true, F4);
                        com.bumptech.glide.d.X(smoothButton3, F4);
                        com.bumptech.glide.d.d0(smoothButton4, F4);
                        appCompatEditText.setText(e.f18553a);
                        final int[] iArr = {e.f18554b, e.f18555c, e.f18556d};
                        final boolean[] zArr = {e.e};
                        String[] strArr = {e.f18557f};
                        String[] strArr2 = {e.g};
                        D3.n nVar4 = new D3.n(iArr, smoothButton, context4, 4);
                        nVar4.run();
                        smoothButton.setOnClickListener(new I3.q(activity, iArr, nVar4, 2));
                        RunnableC1618v runnableC1618v = new RunnableC1618v(smoothButton2, zArr, F4, context4);
                        runnableC1618v.run();
                        smoothButton2.setOnClickListener(new w(10, zArr, runnableC1618v));
                        linearLayout.removeAllViews();
                        int dimensionPixelSize = context4.getResources().getDimensionPixelSize(R.dimen.widget_countdown_icon_badge_size);
                        ArrayList arrayList = new ArrayList(5);
                        RunnableC1618v runnableC1618v2 = new RunnableC1618v(context4, F4, arrayList, strArr);
                        String[] strArr3 = r.f18951d;
                        int i11 = 0;
                        for (int i12 = 5; i11 < i12; i12 = 5) {
                            String str2 = strArr3[i11];
                            int i13 = i11;
                            AppCompatImageView appCompatImageView = new AppCompatImageView(context4, null);
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                            int i14 = dimensionPixelSize;
                            layoutParams.setMarginEnd(Math.max(8, i14 / 4));
                            appCompatImageView.setLayoutParams(layoutParams);
                            int max = Math.max(6, i14 / 5);
                            appCompatImageView.setPadding(max, max, max, max);
                            appCompatImageView.setImageResource(D.f(str2));
                            appCompatImageView.setOnClickListener(new I3.q(strArr, str2, runnableC1618v2, 3));
                            arrayList.add(appCompatImageView);
                            linearLayout.addView(appCompatImageView);
                            i11 = i13 + 1;
                            dimensionPixelSize = i14;
                            strArr2 = strArr2;
                        }
                        final String[] strArr4 = strArr2;
                        runnableC1618v2.run();
                        linearLayout2.removeAllViews();
                        int dimensionPixelSize2 = context4.getResources().getDimensionPixelSize(R.dimen.widget_notes_chip_size);
                        ArrayList arrayList2 = new ArrayList(6);
                        RunnableC1622z runnableC1622z = new RunnableC1622z(arrayList2, strArr4, context4, dimensionPixelSize2, F4, 0);
                        int i15 = dimensionPixelSize2;
                        String[] strArr5 = r.e;
                        int i16 = 0;
                        for (int i17 = 6; i16 < i17; i17 = 6) {
                            String str3 = strArr5[i16];
                            View view3 = new View(context4);
                            String[] strArr6 = strArr;
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i15, i15);
                            int i18 = i15;
                            layoutParams2.setMarginEnd(Math.max(8, i18 / 3));
                            view3.setLayoutParams(layoutParams2);
                            view3.setContentDescription(str3);
                            view3.setOnClickListener(new I3.q(strArr4, str3, runnableC1622z, 1));
                            arrayList2.add(view3);
                            linearLayout2.addView(view3);
                            i16++;
                            strArr = strArr6;
                            i15 = i18;
                            strArr5 = strArr5;
                        }
                        final String[] strArr7 = strArr;
                        runnableC1622z.run();
                        final Dialog dialog2 = new Dialog(activity);
                        dialog2.requestWindowFeature(1);
                        dialog2.setContentView(inflate);
                        dialog2.setCancelable(true);
                        dialog2.setCanceledOnTouchOutside(true);
                        dialog2.setOnDismissListener(new DialogInterfaceOnDismissListenerC1619w(appCompatEditText, 0));
                        smoothButton3.setOnClickListener(new ViewOnClickListenerC1620x(dialog2, 0));
                        smoothButton4.setOnClickListener(new View.OnClickListener() { // from class: com.luutinhit.launcher6.leftpage.widgets.y
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                String str4;
                                int i19 = 0;
                                AppCompatEditText appCompatEditText2 = AppCompatEditText.this;
                                if (appCompatEditText2.getText() != null) {
                                    str4 = appCompatEditText2.getText().toString().trim();
                                } else {
                                    str4 = "";
                                }
                                boolean isEmpty = TextUtils.isEmpty(str4);
                                Context context6 = context4;
                                if (isEmpty) {
                                    str4 = context6.getString(R.string.widget_countdown_default_title);
                                }
                                String str5 = str4;
                                int[] iArr2 = iArr;
                                C c6 = new C(str5, iArr2[0], iArr2[1], iArr2[2], zArr[0], strArr7[0], strArr4[0]);
                                int i20 = widgetId2;
                                if (i20 <= 0) {
                                    ConcurrentHashMap concurrentHashMap = D.f18611a;
                                } else {
                                    D.f18611a.put(Integer.valueOf(i20), c6);
                                    f3.f18262o.execute(new B(c6, context6.getApplicationContext(), i20, i19));
                                }
                                dialog2.dismiss();
                                lVar.run();
                            }
                        });
                        com.bumptech.glide.d.b(dialog2, context4, false);
                        r.f18952f = new WeakReference(dialog2);
                        dialog2.show();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                int[] iArr2 = NotesWidget.f18737r1;
                ((NotesWidget) obj).J0();
                return;
            case 11:
                int i19 = PhotoWidget.f18762k1;
                PhotoWidget photoWidget = (PhotoWidget) obj;
                if (photoWidget.q0()) {
                    photoWidget.performClick();
                    return;
                }
                Launcher l6 = j0.l(photoWidget.getContext());
                if ((l6 == null || !l6.isShaking()) && !photoWidget.q0() && (widgetId = photoWidget.getWidgetId()) > 0) {
                    Context context6 = photoWidget.getContext();
                    if (widgetId > 0 && context6 != null) {
                        PhotoWidget.f18762k1 = widgetId;
                        PhotoWidget.f18763l1 = new WeakReference(photoWidget);
                        context6.getApplicationContext().getSharedPreferences("photo_widget_prefs", 0).edit().putInt("pending_picker_widget_id", widgetId).apply();
                        Object obj2 = context6;
                        while (true) {
                            if (obj2 instanceof ContextWrapper) {
                                ContextWrapper contextWrapper2 = (ContextWrapper) obj2;
                                if (obj2 instanceof Activity) {
                                    activity2 = (Activity) obj2;
                                } else {
                                    obj2 = contextWrapper2.getBaseContext();
                                }
                            }
                        }
                        if (activity2 != null) {
                            Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
                            intent3.addCategory("android.intent.category.OPENABLE");
                            intent3.setType("image/*");
                            intent3.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                            intent3.addFlags(64);
                            intent3.addFlags(1);
                            try {
                                try {
                                    activity2.startActivityForResult(intent3, 1002);
                                    return;
                                } catch (Exception unused3) {
                                    PhotoWidget.I0(context6);
                                    return;
                                }
                            } catch (ActivityNotFoundException unused4) {
                                activity2.startActivityForResult(Intent.createChooser(intent3, "Select Photos"), 1002);
                                return;
                            } catch (Exception unused5) {
                                PhotoWidget.I0(context6);
                                return;
                            }
                        }
                        PhotoWidget.I0(context6);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                com.luutinhit.launcher6.appslibrary.h hVar2 = ((C1831e) obj).f21849q;
                if (hVar2 != null) {
                    hVar2.a();
                    return;
                }
                return;
            case 13:
                ((Launcher) obj).startAppShortcutOrInfoActivity(view);
                return;
            case 14:
                int i20 = SlidingUpWidgetsAppStyle.f0;
                ((SlidingUpWidgetsAppStyle) obj).setPanelState(eVar);
                return;
            case 15:
                int i21 = SlidingUpWidgetsList.f18453g0;
                ((SlidingUpWidgetsList) obj).setPanelState(eVar);
                return;
            case 16:
                InfoProvided infoProvided = (InfoProvided) obj;
                if (!TextUtils.isEmpty(infoProvided.f19247q)) {
                    Context context7 = view.getContext();
                    if ("open_weather".equals(infoProvided.f19247q)) {
                        i6 = R.string.weather_provider_url_open_weather;
                    } else {
                        i6 = R.string.weather_provider_url_visual_crossing;
                    }
                    try {
                        Intent intent4 = new Intent("android.intent.action.VIEW", Uri.parse(context7.getString(i6)));
                        if (!(context7 instanceof Activity)) {
                            intent4.addFlags(268435456);
                        }
                        context7.startActivity(intent4);
                        return;
                    } catch (Throwable unused6) {
                        return;
                    }
                }
                return;
            default:
                ((d0) obj).a();
                return;
        }
    }
}

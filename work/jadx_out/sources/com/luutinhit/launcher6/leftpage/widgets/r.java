package com.luutinhit.launcher6.leftpage.widgets;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.ConstraintLayoutRound;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f18948a = false;

    /* renamed from: b, reason: collision with root package name */
    public static Method f18949b = null;

    /* renamed from: c, reason: collision with root package name */
    public static Method f18950c = null;

    /* renamed from: f, reason: collision with root package name */
    public static WeakReference f18952f = null;

    /* renamed from: h, reason: collision with root package name */
    public static WeakReference f18953h = null;

    /* renamed from: i, reason: collision with root package name */
    public static volatile boolean f18954i = false;

    /* renamed from: j, reason: collision with root package name */
    public static volatile boolean f18955j = false;

    /* renamed from: k, reason: collision with root package name */
    public static WeakReference f18956k;

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f18951d = {"star", "heart", "cake", "plane", "calendar"};
    public static final String[] e = {"glass", "blue", "pink", "amber", "green", "dark"};
    public static final String[] g = {"glass", "yellow", "blue", "green", "pink", "dark"};

    public static void a(final Context context, LinearLayout linearLayout, ArrayList arrayList, final ArrayList arrayList2, String str, boolean z5, final boolean z6) {
        int i6;
        int i7;
        final int size = arrayList.size();
        LinearLayoutRound linearLayoutRound = new LinearLayoutRound(context, null);
        linearLayoutRound.setOrientation(0);
        linearLayoutRound.setGravity(16);
        linearLayoutRound.setRoundRadius(context.getResources().getDimensionPixelSize(R.dimen.smooth_dialog_input_corner_radius));
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.smooth_dialog_input_padding_horizontal);
        linearLayoutRound.setPadding(dimensionPixelSize, 0, dimensionPixelSize / 2, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, context.getResources().getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_height));
        layoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_spacing);
        linearLayoutRound.setLayoutParams(layoutParams);
        AppCompatEditText appCompatEditText = new AppCompatEditText(context, null);
        appCompatEditText.setBackground(null);
        appCompatEditText.setHint(R.string.widget_notes_item_hint);
        appCompatEditText.setText(str);
        appCompatEditText.setMaxLines(1);
        appCompatEditText.setTextSize(14.0f);
        appCompatEditText.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
        com.bumptech.glide.d.b0(linearLayoutRound, appCompatEditText, z6);
        final AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.widget_notes_checkbox_size) + 16;
        appCompatImageView.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2));
        appCompatImageView.setPadding(8, 8, 8, 8);
        if (z5) {
            i6 = R.drawable.ic_widget_check;
        } else {
            i6 = R.drawable.ic_widget_note;
        }
        appCompatImageView.setImageResource(i6);
        if (z5) {
            if (z6) {
                i7 = R.color.smooth_dialog_accent_dark;
            } else {
                i7 = R.color.smooth_dialog_accent_light;
            }
        } else {
            i7 = R.color.smooth_dialog_hint;
        }
        appCompatImageView.setColorFilter(android.support.v4.media.session.i.l(context, i7));
        arrayList.add(appCompatEditText);
        arrayList2.add(Boolean.valueOf(z5));
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.luutinhit.launcher6.leftpage.widgets.T
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8;
                int i9;
                ArrayList arrayList3 = arrayList2;
                int size2 = arrayList3.size();
                int i10 = size;
                if (i10 < size2) {
                    boolean booleanValue = ((Boolean) arrayList3.get(i10)).booleanValue();
                    arrayList3.set(i10, Boolean.valueOf(!booleanValue));
                    if (!booleanValue) {
                        i8 = R.drawable.ic_widget_check;
                    } else {
                        i8 = R.drawable.ic_widget_note;
                    }
                    AppCompatImageView appCompatImageView2 = appCompatImageView;
                    appCompatImageView2.setImageResource(i8);
                    if (!booleanValue) {
                        if (z6) {
                            i9 = R.color.smooth_dialog_accent_dark;
                        } else {
                            i9 = R.color.smooth_dialog_accent_light;
                        }
                    } else {
                        i9 = R.color.smooth_dialog_hint;
                    }
                    appCompatImageView2.setColorFilter(android.support.v4.media.session.i.l(context, i9));
                }
            }
        });
        linearLayoutRound.addView(appCompatImageView);
        linearLayoutRound.addView(appCompatEditText);
        linearLayout.addView(linearLayoutRound);
    }

    public static void b(View view, boolean z5, boolean z6, int i6, float f6) {
        if (view != null) {
            if (z5) {
                view.setBackgroundResource(0);
                if (view.getElevation() != 0.0f) {
                    view.setElevation(0.0f);
                }
                if (view.getClipToOutline()) {
                    view.setClipToOutline(false);
                }
            } else {
                view.setBackgroundResource(i6);
                if (view.getElevation() != f6) {
                    view.setElevation(f6);
                }
                if (!view.getClipToOutline()) {
                    view.setClipToOutline(true);
                }
            }
            boolean z7 = view instanceof ConstraintLayoutRound;
            if (z7) {
                ((ConstraintLayoutRound) view).setGlassEdgeEnabled(z6);
            } else if (view instanceof LinearLayoutRound) {
                ((LinearLayoutRound) view).setGlassEdgeEnabled(z6);
            }
            if (z7) {
                ((ConstraintLayoutRound) view).f18021A = false;
            } else if (view instanceof LinearLayoutRound) {
                ((LinearLayoutRound) view).f18125B = false;
            }
        }
    }

    public static ArrayList c(Context context) {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new C1614q(1, 92, context.getString(R.string.widget_battery_phone), false));
        arrayList.add(new C1614q(2, 84, "Pods", false));
        arrayList.add(new C1614q(3, 76, "Watch", false));
        arrayList.add(new C1614q(4, 60, "Speaker", false));
        return arrayList;
    }

    public static int d(BluetoothDevice bluetoothDevice, String str) {
        try {
            BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
            if (bluetoothClass != null) {
                int majorDeviceClass = bluetoothClass.getMajorDeviceClass();
                int deviceClass = bluetoothClass.getDeviceClass();
                if (majorDeviceClass != 1792 && deviceClass != 1796) {
                    if (majorDeviceClass == 1024) {
                        if (deviceClass != 1044 && deviceClass != 1052) {
                            return 2;
                        }
                        return 4;
                    }
                    if (majorDeviceClass == 512) {
                        return 1;
                    }
                } else {
                    return 3;
                }
            }
        } catch (Throwable unused) {
        }
        String lowerCase = str.toLowerCase();
        if (!lowerCase.contains("watch") && !lowerCase.contains("band") && !lowerCase.contains("fit")) {
            if (!lowerCase.contains("speaker") && !lowerCase.contains("sound") && !lowerCase.contains("boom")) {
                if (!lowerCase.contains("pod") && !lowerCase.contains("bud") && !lowerCase.contains("head") && !lowerCase.contains("ear")) {
                    return 5;
                }
                return 2;
            }
            return 4;
        }
        return 3;
    }

    public static boolean e(Context context) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31 && android.support.v4.media.session.i.f(context, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return false;
        }
        return true;
    }

    public static boolean f(Context context) {
        if (!f18954i && context != null) {
            try {
                f18955j = e5.b.x(context.getApplicationContext()).getBoolean("preference_weather_widget_liquid_glass", false);
                f18954i = true;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return f18955j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int g(Context context, String str) {
        char c6;
        switch (str.hashCode()) {
            case 3027034:
                if (str.equals("blue")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case 3075958:
                if (str.equals("dark")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 3441014:
                if (str.equals("pink")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 92926179:
                if (str.equals("amber")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case 98436988:
                if (str.equals("glass")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 98619139:
                if (str.equals("green")) {
                    c6 = 3;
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
                        if (c6 != 4) {
                            return android.support.v4.media.session.i.l(context, R.color.widget_countdown_blue);
                        }
                        return android.support.v4.media.session.i.l(context, R.color.widget_countdown_dark);
                    }
                    return android.support.v4.media.session.i.l(context, R.color.widget_countdown_green);
                }
                return android.support.v4.media.session.i.l(context, R.color.widget_countdown_amber);
            }
            return android.support.v4.media.session.i.l(context, R.color.widget_countdown_pink);
        }
        return 1722337256;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int h(Context context, String str) {
        char c6;
        switch (str.hashCode()) {
            case -734239628:
                if (str.equals("yellow")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case 3027034:
                if (str.equals("blue")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 3075958:
                if (str.equals("dark")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 3441014:
                if (str.equals("pink")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 98436988:
                if (str.equals("glass")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 98619139:
                if (str.equals("green")) {
                    c6 = 2;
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
                        if (c6 != 4) {
                            return android.support.v4.media.session.i.l(context, R.color.widget_notes_yellow_accent);
                        }
                        return android.support.v4.media.session.i.l(context, R.color.widget_notes_dark_bg);
                    }
                    return android.support.v4.media.session.i.l(context, R.color.widget_notes_pink_accent);
                }
                return android.support.v4.media.session.i.l(context, R.color.widget_notes_green_accent);
            }
            return android.support.v4.media.session.i.l(context, R.color.widget_notes_blue_accent);
        }
        return 1722337256;
    }

    public static void i(w3.k0 k0Var, TextView textView, ImageView imageView, TextView textView2, TextView textView3, TextView textView4) {
        Context context;
        int C2;
        if (k0Var != null) {
            try {
                SharedPreferences sharedPreferences = k0Var.f24797a;
                String f6 = k0Var.f("weather_state");
                if (!TextUtils.isEmpty(f6) && textView != null) {
                    textView.setText(f6);
                }
                if (imageView != null) {
                    int i6 = sharedPreferences.getInt("current_weather_code", -1);
                    if (i6 >= 0) {
                        C2 = com.luutinhit.weather.network.n.q(i6, k0Var.f("current_weather_icon"));
                    } else {
                        C2 = com.luutinhit.weather.network.n.C(sharedPreferences.getInt("current_drawable_id", R.drawable.ic_partly_sunny), R.drawable.ic_partly_sunny);
                        Context context2 = imageView.getContext();
                        if (context2 != null) {
                            com.luutinhit.weather.network.n.D(context2, new B3.t(10, k0Var, imageView));
                        }
                    }
                    imageView.setImageResource(C2);
                }
                String string = sharedPreferences.getString("current_temp", "");
                if (!TextUtils.isEmpty(string) && textView2 != null) {
                    textView2.setText(string);
                }
                String str = null;
                if (textView3 != null) {
                    context = textView3.getContext();
                } else if (textView != null) {
                    context = textView.getContext();
                } else {
                    context = null;
                }
                if (context != null) {
                    str = com.luutinhit.weather.network.n.g(context);
                }
                if (TextUtils.isEmpty(str)) {
                    str = k0Var.f("city");
                }
                if (!TextUtils.isEmpty(str)) {
                    if (textView3 != null) {
                        textView3.setText(str);
                    }
                    if (textView4 != null) {
                        String f7 = k0Var.f("current_temp_high");
                        String f8 = k0Var.f("current_temp_low");
                        if (!TextUtils.isEmpty(f7) || !TextUtils.isEmpty(f8)) {
                            textView4.setText("H:" + f7 + " L:" + f8);
                        }
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public static void j(boolean z5) {
        f18955j = z5;
        f18954i = true;
    }

    public static boolean k(BaseWeatherWidget baseWeatherWidget, Launcher launcher, boolean z5, View... viewArr) {
        boolean z6;
        if (!z5 && f(baseWeatherWidget.getContext())) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean B5 = baseWeatherWidget.B();
        if (z6) {
            baseWeatherWidget.setGlassEnabled(true);
            if (baseWeatherWidget.getBackdropManager() == null) {
                if (launcher == null) {
                    launcher = w3.j0.l(baseWeatherWidget.getContext());
                }
                if (launcher != null && launcher.getLiquidGlassBackdropManager() != null) {
                    baseWeatherWidget.setBackdropManager(launcher.getLiquidGlassBackdropManager());
                }
            }
        } else {
            baseWeatherWidget.setGlassEnabled(false);
            if (baseWeatherWidget.getBackdropManager() != null) {
                baseWeatherWidget.setBackdropManager(null);
            }
        }
        boolean B6 = baseWeatherWidget.B();
        if (B5 != B6) {
            for (View view : viewArr) {
                if (view instanceof ConstraintLayoutRound) {
                    ((ConstraintLayoutRound) view).f18021A = false;
                } else if (view instanceof LinearLayoutRound) {
                    ((LinearLayoutRound) view).f18125B = false;
                }
            }
        }
        return B6;
    }
}

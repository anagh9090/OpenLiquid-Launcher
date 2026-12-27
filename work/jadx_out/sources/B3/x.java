package B3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.C1561c2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.S;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.leftpage.widgets.AnalogClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.BatteryWidget2x2;
import com.luutinhit.launcher6.leftpage.widgets.BatteryWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.CalendarWidget;
import com.luutinhit.launcher6.leftpage.widgets.CalendarWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.CountdownWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.CountdownWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.DigitalClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.FavoriteContactWidget;
import com.luutinhit.launcher6.leftpage.widgets.MusicWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.MusicWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.NotesWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.NotesWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.PhotoWidget;
import com.luutinhit.launcher6.leftpage.widgets.PhotoWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.PhotoWidget_4x2;
import com.luutinhit.launcher6.leftpage.widgets.WeatherWidget;
import com.luutinhit.launcher6.leftpage.widgets.WeatherWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.WorldClockWidget_4x2;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import java.util.ArrayList;
import r0.AbstractC2049D;
import r0.e0;
import s3.C2117f;
import s3.C2119h;

/* loaded from: classes.dex */
public final class x extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public final Launcher f640n;

    /* renamed from: o, reason: collision with root package name */
    public final LayoutInflater f641o;

    /* renamed from: p, reason: collision with root package name */
    public C2119h f642p;

    /* renamed from: q, reason: collision with root package name */
    public final WidgetsContainerView f643q;

    /* renamed from: r, reason: collision with root package name */
    public final WidgetsContainerView f644r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f645s;

    /* renamed from: t, reason: collision with root package name */
    public final WidgetsContainerView f646t;

    public x(Context context, WidgetsContainerView widgetsContainerView, WidgetsContainerView widgetsContainerView2, WidgetsContainerView widgetsContainerView3, Launcher launcher) {
        this.f641o = LayoutInflater.from(context);
        this.f646t = widgetsContainerView3;
        this.f643q = widgetsContainerView;
        this.f644r = widgetsContainerView2;
        this.f640n = launcher;
        Resources resources = launcher.getResources();
        C1555b0 deviceProfile = launcher.getDeviceProfile();
        if (!deviceProfile.e && !deviceProfile.f17802d) {
            return;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Rect rect = f3.f18250a;
        Math.round(TypedValue.applyDimension(1, 56.0f, displayMetrics));
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        C2119h c2119h = this.f642p;
        if (c2119h == null) {
            return 0;
        }
        return c2119h.f24065b.size();
    }

    @Override // r0.AbstractC2049D
    public final long d(int i6) {
        return i6;
    }

    @Override // r0.AbstractC2049D
    public final int e(int i6) {
        C2119h c2119h = this.f642p;
        if (c2119h == null || c2119h.f24065b.size() != this.f642p.f24064a.size() || i6 != 0) {
            return 2;
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0077 A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:2:0x0000, B:5:0x0009, B:10:0x000f, B:14:0x001b, B:15:0x0023, B:19:0x0030, B:22:0x0039, B:23:0x0042, B:26:0x004f, B:33:0x0061, B:36:0x0077, B:38:0x007e, B:40:0x0091, B:42:0x0095, B:43:0x009b, B:44:0x009e, B:46:0x00b3, B:49:0x00b9, B:51:0x00c1, B:52:0x00c9, B:53:0x00d8, B:55:0x00ed, B:57:0x0100, B:59:0x0104, B:60:0x010a, B:61:0x010d), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x004c  */
    @Override // r0.AbstractC2049D
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(e0 e0Var, int i6) {
        C2117f c2117f;
        C2119h c2119h;
        ArrayList arrayList;
        int i7;
        int e;
        int hashCode;
        C2117f c2117f2;
        try {
            int h6 = e0Var.h();
            if (h6 != -1) {
                i6 = h6;
            }
            C2119h c2119h2 = this.f642p;
            if (c2119h2 != null) {
                ArrayList arrayList2 = c2119h2.f24065b;
                ArrayList arrayList3 = null;
                if (i6 < arrayList2.size() && i6 >= 0) {
                    c2117f = (C2117f) arrayList2.get(i6);
                    c2119h = this.f642p;
                    arrayList = c2119h.f24065b;
                    if (i6 < arrayList.size() && i6 >= 0 && (c2117f2 = (C2117f) arrayList.get(i6)) != null) {
                        arrayList3 = (ArrayList) c2119h.f24067d.get(c2117f2);
                    }
                    Launcher launcher = this.f640n;
                    if (!this.f645s) {
                        i7 = R.color.white;
                    } else {
                        i7 = R.color.black;
                    }
                    int l2 = android.support.v4.media.session.i.l(launcher, i7);
                    e = e(i6);
                    if (e == 1) {
                        if (e == 2 && c2117f != null) {
                            y yVar = (y) e0Var;
                            TextViewCustomFont textViewCustomFont = yVar.f649G;
                            yVar.f648F.l0(c2117f);
                            textViewCustomFont.setText(c2117f.f18371y);
                            textViewCustomFont.setTextColor(l2);
                            return;
                        }
                        return;
                    }
                    v vVar = (v) e0Var;
                    D3.y yVar2 = vVar.f596E;
                    if (yVar2 != null) {
                        s(yVar2, WeatherWidget.class.getName(), vVar.f616Y, R.string.weather, l2);
                        if (!vVar.f635s0) {
                            if (yVar2 instanceof WeatherWidget) {
                                ((WeatherWidget) yVar2).I0();
                            } else {
                                yVar2.j0(false);
                            }
                        }
                    }
                    s(vVar.f597F, BatteryWidget2x2.class.getName(), vVar.f617Z, R.string.battery, l2);
                    D3.y yVar3 = vVar.f598G;
                    if (yVar3 != null) {
                        if ((yVar3 instanceof PhotoWidget) && arrayList3 != null && vVar.f636t0 != (hashCode = arrayList3.hashCode())) {
                            vVar.f636t0 = hashCode;
                            ((PhotoWidget) yVar3).n0(hashCode);
                        }
                        s(yVar3, PhotoWidget_2x2.class.getName(), vVar.f618a0, R.string.picture, l2);
                    }
                    s(vVar.f599H, DigitalClockWidget_2x2.class.getName(), vVar.f619b0, R.string.clock, l2);
                    D3.y yVar4 = vVar.f601J;
                    if (yVar4 != null) {
                        s(yVar4, WeatherWidget_2x2.class.getName(), vVar.f621d0, R.string.weather, l2);
                        if (!vVar.f635s0) {
                            if (yVar4 instanceof WeatherWidget_2x2) {
                                ((WeatherWidget_2x2) yVar4).I0();
                            } else {
                                yVar4.j0(false);
                            }
                        }
                    }
                    vVar.f635s0 = true;
                    s(vVar.f602K, CalendarWidget_2x2.class.getName(), vVar.f622e0, R.string.calendar, l2);
                    s(vVar.f600I, AnalogClockWidget_2x2.class.getName(), vVar.f620c0, R.string.clock, l2);
                    s(vVar.f603L, FavoriteContactWidget.class.getName(), vVar.f0, R.string.contact, l2);
                    s(vVar.f604M, AppSuggestionsWidget.class.getName(), vVar.f623g0, R.string.suggestions, l2);
                    s(vVar.f608Q, AppSuggestionsWidget_2x2.class.getName(), vVar.f627k0, R.string.suggestions, l2);
                    s(vVar.f605N, MusicWidget_2x2.class.getName(), vVar.f624h0, R.string.widget_music, l2);
                    s(vVar.f606O, NotesWidget_2x2.class.getName(), vVar.f625i0, R.string.widget_notes, l2);
                    s(vVar.f609R, MusicWidget_4x2.class.getName(), vVar.f628l0, R.string.widget_music, l2);
                    s(vVar.f610S, BatteryWidget_4x2.class.getName(), vVar.f629m0, R.string.battery, l2);
                    s(vVar.f611T, CalendarWidget.class.getName(), vVar.f630n0, R.string.calendar, l2);
                    s(vVar.f612U, PhotoWidget_4x2.class.getName(), vVar.f631o0, R.string.picture, l2);
                    s(vVar.f607P, CountdownWidget_2x2.class.getName(), vVar.f626j0, R.string.widget_countdown, l2);
                    s(vVar.f613V, NotesWidget_4x2.class.getName(), vVar.f632p0, R.string.widget_notes, l2);
                    s(vVar.f614W, CountdownWidget_4x2.class.getName(), vVar.f633q0, R.string.widget_countdown, l2);
                    s(vVar.f615X, WorldClockWidget_4x2.class.getName(), vVar.f634r0, R.string.widget_world_clock, l2);
                    return;
                }
                c2117f = null;
                c2119h = this.f642p;
                arrayList = c2119h.f24065b;
                if (i6 < arrayList.size()) {
                    arrayList3 = (ArrayList) c2119h.f24067d.get(c2117f2);
                }
                Launcher launcher2 = this.f640n;
                if (!this.f645s) {
                }
                int l22 = android.support.v4.media.session.i.l(launcher2, i7);
                e = e(i6);
                if (e == 1) {
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [r0.e0, B3.v] */
    /* JADX WARN: Type inference failed for: r5v4, types: [B3.y, r0.e0, java.lang.Object] */
    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        LayoutInflater layoutInflater = this.f641o;
        if (i6 != 1) {
            ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.widgets_list_row_view, viewGroup, false);
            ?? e0Var = new e0(viewGroup2);
            e0Var.f647E = viewGroup2;
            BubbleTextView bubbleTextView = (BubbleTextView) viewGroup2.findViewById(R.id.section);
            e0Var.f648F = bubbleTextView;
            bubbleTextView.setGlassEligibleSurface(false);
            bubbleTextView.getName().setVisibility(8);
            e0Var.f649G = (TextViewCustomFont) viewGroup2.findViewById(R.id.widget_app_name);
            viewGroup2.setOnClickListener(new w(0, this, e0Var));
            return e0Var;
        }
        View inflate = layoutInflater.inflate(R.layout.widgets_full_row_view, viewGroup, false);
        ?? e0Var2 = new e0(inflate);
        e0Var2.f636t0 = Integer.MIN_VALUE;
        e0Var2.f596E = (D3.y) inflate.findViewById(R.id.widget_full_preview_item);
        e0Var2.f597F = (D3.y) inflate.findViewById(R.id.widget_square_preview_item_1);
        e0Var2.f598G = (D3.y) inflate.findViewById(R.id.widget_square_preview_item_2);
        e0Var2.f599H = (D3.y) inflate.findViewById(R.id.widget_square_preview_item_clock);
        e0Var2.f600I = (D3.y) inflate.findViewById(R.id.widget_square_preview_item_analog_clock);
        e0Var2.f601J = (D3.y) inflate.findViewById(R.id.widget_square_preview_item_weather);
        e0Var2.f602K = (D3.y) inflate.findViewById(R.id.widget_square_preview_item_calendar);
        e0Var2.f603L = (D3.y) inflate.findViewById(R.id.widget_full_preview_item_contact);
        e0Var2.f604M = (D3.y) inflate.findViewById(R.id.widget_full_preview_item_suggestions);
        e0Var2.f605N = (D3.y) inflate.findViewById(R.id.widget_square_preview_item_music);
        e0Var2.f606O = (D3.y) inflate.findViewById(R.id.widget_square_preview_item_notes);
        e0Var2.f607P = (D3.y) inflate.findViewById(R.id.widget_square_preview_item_countdown);
        e0Var2.f608Q = (D3.y) inflate.findViewById(R.id.widget_square_preview_item_suggestions);
        e0Var2.f609R = (D3.y) inflate.findViewById(R.id.widget_full_preview_item_music);
        e0Var2.f610S = (D3.y) inflate.findViewById(R.id.widget_full_preview_item_battery);
        e0Var2.f611T = (D3.y) inflate.findViewById(R.id.widget_full_preview_item_calendar);
        e0Var2.f612U = (D3.y) inflate.findViewById(R.id.widget_full_preview_item_photo);
        e0Var2.f613V = (D3.y) inflate.findViewById(R.id.widget_full_preview_item_notes);
        e0Var2.f614W = (D3.y) inflate.findViewById(R.id.widget_full_preview_item_countdown);
        e0Var2.f615X = (D3.y) inflate.findViewById(R.id.widget_full_preview_item_world_clock);
        e0Var2.f616Y = (TextViewCustomFont) inflate.findViewById(R.id.widget_full_preview_text);
        e0Var2.f617Z = (TextViewCustomFont) inflate.findViewById(R.id.widget_square_preview_text_1);
        e0Var2.f618a0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_square_preview_text_2);
        e0Var2.f619b0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_square_preview_text_clock);
        e0Var2.f620c0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_square_preview_text_analog_clock);
        e0Var2.f621d0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_square_preview_text_weather);
        e0Var2.f622e0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_square_preview_text_calendar);
        e0Var2.f0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_full_preview_text_contact);
        e0Var2.f623g0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_full_preview_text_suggestions);
        e0Var2.f624h0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_square_preview_text_music);
        e0Var2.f625i0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_square_preview_text_notes);
        e0Var2.f626j0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_square_preview_text_countdown);
        e0Var2.f627k0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_square_preview_text_suggestions);
        e0Var2.f628l0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_full_preview_text_music);
        e0Var2.f629m0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_full_preview_text_battery);
        e0Var2.f630n0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_full_preview_text_calendar);
        e0Var2.f631o0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_full_preview_text_photo);
        e0Var2.f632p0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_full_preview_text_notes);
        e0Var2.f633q0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_full_preview_text_countdown);
        e0Var2.f634r0 = (TextViewCustomFont) inflate.findViewById(R.id.widget_full_preview_text_world_clock);
        return e0Var2;
    }

    public final void s(D3.y yVar, String str, View view, int i6, int i7) {
        S customAppWidget;
        if (yVar != null) {
            yVar.setOnClickListener(this.f643q);
            yVar.setOnLongClickListener(this.f644r);
            if (!(yVar.getTag() instanceof c) && (customAppWidget = Launcher.getCustomAppWidget(str)) != null) {
                Launcher launcher = this.f640n;
                yVar.setTag(new c(launcher, new C1561c2(launcher, customAppWidget)));
                yVar.setVisibility(0);
            }
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                textView.setText(i6);
                textView.setTextColor(i7);
            }
        }
    }

    @Override // r0.AbstractC2049D
    public final void q(e0 e0Var) {
    }
}

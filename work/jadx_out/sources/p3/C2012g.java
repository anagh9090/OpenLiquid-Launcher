package p3;

import I3.n;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.leftpage.widgets.AnalogClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.CountdownWidget;
import com.luutinhit.launcher6.leftpage.widgets.DigitalClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.NotesWidget;
import com.luutinhit.launcher6.leftpage.widgets.PhotoWidget;
import com.luutinhit.launcher6.leftpage.widgets.ViewOnLongClickListenerC1604g;
import com.luutinhit.launcher6.leftpage.widgets.WorldClockWidget_4x2;
import com.luutinhit.launcher6.util.DeleteCircleView;
import com.luutinhit.launcher6.util.EditWidgetButton;
import java.util.ArrayList;
import o3.ViewOnClickListenerC1988d;
import r0.AbstractC2049D;
import r0.C2058M;
import r0.e0;
import r3.C2093a;
import w3.j0;

/* renamed from: p3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2012g extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public final ViewOnClickListenerC1988d f23451n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f23452o;

    /* renamed from: p, reason: collision with root package name */
    public RecyclerView f23453p;

    /* renamed from: q, reason: collision with root package name */
    public ViewOnClickListenerC1988d f23454q;

    public C2012g(ViewOnClickListenerC1988d viewOnClickListenerC1988d, ArrayList arrayList) {
        this.f23451n = viewOnClickListenerC1988d;
        this.f23452o = arrayList;
        r();
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        ArrayList arrayList = this.f23452o;
        if (arrayList == null) {
            return 1;
        }
        return arrayList.size() + 1;
    }

    @Override // r0.AbstractC2049D
    public final long d(int i6) {
        ArrayList arrayList = this.f23452o;
        if (arrayList != null && i6 < arrayList.size()) {
            return ((C2093a) arrayList.get(i6)).f23900a;
        }
        return -9999L;
    }

    @Override // r0.AbstractC2049D
    public final int e(int i6) {
        ArrayList arrayList = this.f23452o;
        if (arrayList != null) {
            if (i6 == c() - 1) {
                return 100;
            }
            return ((C2093a) arrayList.get(i6)).e;
        }
        return 0;
    }

    @Override // r0.AbstractC2049D
    public final void i(RecyclerView recyclerView) {
        this.f23453p = recyclerView;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        boolean z5;
        boolean z6;
        final int i7 = 0;
        final int i8 = 1;
        if (e0Var instanceof C2010e) {
            EditWidgetButton editWidgetButton = (EditWidgetButton) e0Var.f23681k.findViewById(R.id.btn_edit_widget);
            if (editWidgetButton != null) {
                Launcher l2 = j0.l(e0Var.f23681k.getContext());
                if (l2 != null && l2.isDarkMode) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                editWidgetButton.i0(z6, Launcher.isUseLiquidGlass);
                editWidgetButton.invalidate();
                editWidgetButton.setOnClickListener(new View.OnClickListener(this) { // from class: p3.a

                    /* renamed from: l, reason: collision with root package name */
                    public final /* synthetic */ C2012g f23438l;

                    {
                        this.f23438l = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i7) {
                            case 0:
                                ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.f23438l.f23454q;
                                if (viewOnClickListenerC1988d != null && !viewOnClickListenerC1988d.f23322C) {
                                    viewOnClickListenerC1988d.f23332q.setVisibility(0);
                                    viewOnClickListenerC1988d.f23331p.setVisibility(0);
                                    viewOnClickListenerC1988d.G();
                                    return;
                                }
                                return;
                            default:
                                ViewOnClickListenerC1988d viewOnClickListenerC1988d2 = this.f23438l.f23454q;
                                if (viewOnClickListenerC1988d2 != null && !viewOnClickListenerC1988d2.f23322C) {
                                    viewOnClickListenerC1988d2.f23332q.setVisibility(0);
                                    viewOnClickListenerC1988d2.f23331p.setVisibility(0);
                                    viewOnClickListenerC1988d2.G();
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            e0Var.f23681k.setOnClickListener(new View.OnClickListener(this) { // from class: p3.a

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ C2012g f23438l;

                {
                    this.f23438l = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i8) {
                        case 0:
                            ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.f23438l.f23454q;
                            if (viewOnClickListenerC1988d != null && !viewOnClickListenerC1988d.f23322C) {
                                viewOnClickListenerC1988d.f23332q.setVisibility(0);
                                viewOnClickListenerC1988d.f23331p.setVisibility(0);
                                viewOnClickListenerC1988d.G();
                                return;
                            }
                            return;
                        default:
                            ViewOnClickListenerC1988d viewOnClickListenerC1988d2 = this.f23438l.f23454q;
                            if (viewOnClickListenerC1988d2 != null && !viewOnClickListenerC1988d2.f23322C) {
                                viewOnClickListenerC1988d2.f23332q.setVisibility(0);
                                viewOnClickListenerC1988d2.f23331p.setVisibility(0);
                                viewOnClickListenerC1988d2.G();
                                return;
                            }
                            return;
                    }
                }
            });
            return;
        }
        if (e0Var instanceof C2011f) {
            C2093a c2093a = (C2093a) this.f23452o.get(i6);
            C2011f c2011f = (C2011f) e0Var;
            DeleteCircleView deleteCircleView = c2011f.f23448E;
            if (deleteCircleView != null) {
                deleteCircleView.setOnClickListener(new n(this, i6, c2093a, i8));
            }
            r0.j0 j0Var = (r0.j0) c2011f.f23681k.getLayoutParams();
            if (j0Var != null) {
                int i9 = c2093a.e;
                c2011f.f23450G.getClass();
                if (i9 == 100 || i9 % 10 == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                j0Var.f23763f = z5;
            }
            int e = e(i6);
            View view = e0Var.f23681k;
            if (e == 22) {
                final int i10 = c2093a.f23900a;
                int i11 = DigitalClockWidget_2x2.f18612p1;
                if (i10 > 0 && i10 < 1000000) {
                    i10 += 1000000;
                }
                if (view instanceof DigitalClockWidget_2x2) {
                    ((DigitalClockWidget_2x2) view).n0(i10);
                }
                view.setOnClickListener(new View.OnClickListener(this) { // from class: p3.b

                    /* renamed from: l, reason: collision with root package name */
                    public final /* synthetic */ C2012g f23440l;

                    {
                        this.f23440l = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Launcher l5;
                        Launcher l6;
                        switch (i7) {
                            case 0:
                                ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.f23440l.f23451n;
                                if ((viewOnClickListenerC1988d == null || !viewOnClickListenerC1988d.f23322C) && (l5 = j0.l(view2.getContext())) != null) {
                                    l5.showWidgetConfigOverlay(view2, i10);
                                    return;
                                }
                                return;
                            default:
                                ViewOnClickListenerC1988d viewOnClickListenerC1988d2 = this.f23440l.f23451n;
                                if ((viewOnClickListenerC1988d2 == null || !viewOnClickListenerC1988d2.f23322C) && (l6 = j0.l(view2.getContext())) != null) {
                                    l6.showWidgetConfigOverlay(view2, i10);
                                    return;
                                }
                                return;
                        }
                    }
                });
            } else if (e == 24) {
                final int i12 = c2093a.f23900a;
                int i13 = AnalogClockWidget_2x2.f18466p1;
                if (i12 > 0 && i12 < 1000000) {
                    i12 += 1000000;
                }
                if (view instanceof AnalogClockWidget_2x2) {
                    ((AnalogClockWidget_2x2) view).n0(i12);
                }
                view.setOnClickListener(new View.OnClickListener(this) { // from class: p3.b

                    /* renamed from: l, reason: collision with root package name */
                    public final /* synthetic */ C2012g f23440l;

                    {
                        this.f23440l = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Launcher l5;
                        Launcher l6;
                        switch (i8) {
                            case 0:
                                ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.f23440l.f23451n;
                                if ((viewOnClickListenerC1988d == null || !viewOnClickListenerC1988d.f23322C) && (l5 = j0.l(view2.getContext())) != null) {
                                    l5.showWidgetConfigOverlay(view2, i12);
                                    return;
                                }
                                return;
                            default:
                                ViewOnClickListenerC1988d viewOnClickListenerC1988d2 = this.f23440l.f23451n;
                                if ((viewOnClickListenerC1988d2 == null || !viewOnClickListenerC1988d2.f23322C) && (l6 = j0.l(view2.getContext())) != null) {
                                    l6.showWidgetConfigOverlay(view2, i12);
                                    return;
                                }
                                return;
                        }
                    }
                });
            } else if ((view instanceof PhotoWidget) || (view instanceof NotesWidget) || (view instanceof CountdownWidget) || (view instanceof WorldClockWidget_4x2)) {
                D3.d dVar = (D3.d) view;
                int i14 = c2093a.f23900a;
                int i15 = PhotoWidget.f18762k1;
                if (i14 > 0) {
                    i14 += 1000000;
                }
                dVar.n0(i14);
            }
            ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.f23451n;
            if (viewOnClickListenerC1988d != null) {
                if (viewOnClickListenerC1988d.f23322C) {
                    c2011f.H();
                } else {
                    c2011f.F();
                }
            }
            e0Var.f23681k.setOnLongClickListener(new ViewOnLongClickListenerC1604g(i8, this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [r0.M] */
    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        View view;
        boolean z5 = false;
        if (i6 != 10) {
            if (i6 != 11) {
                if (i6 != 20) {
                    if (i6 != 21) {
                        if (i6 != 22) {
                            if (i6 != 24) {
                                if (i6 != 100) {
                                    if (i6 != 121) {
                                        if (i6 != 30) {
                                            if (i6 != 31) {
                                                if (i6 != 40) {
                                                    if (i6 != 41) {
                                                        if (i6 != 50 && i6 != 51) {
                                                            if (i6 != 60) {
                                                                if (i6 != 61) {
                                                                    if (i6 != 70) {
                                                                        if (i6 != 71) {
                                                                            if (i6 != 80) {
                                                                                if (i6 != 81) {
                                                                                    if (i6 != 90) {
                                                                                        if (i6 != 91) {
                                                                                            if (i6 != 110) {
                                                                                                if (i6 != 111) {
                                                                                                    view = null;
                                                                                                } else {
                                                                                                    view = Up.g(viewGroup, R.layout.widget_countdown_4x2, viewGroup, false);
                                                                                                }
                                                                                            } else {
                                                                                                view = Up.g(viewGroup, R.layout.widget_countdown_2x2, viewGroup, false);
                                                                                            }
                                                                                        } else {
                                                                                            view = Up.g(viewGroup, R.layout.widget_notes_4x2, viewGroup, false);
                                                                                        }
                                                                                    } else {
                                                                                        view = Up.g(viewGroup, R.layout.widget_notes_2x2, viewGroup, false);
                                                                                    }
                                                                                } else {
                                                                                    view = Up.g(viewGroup, R.layout.widget_music_4x2, viewGroup, false);
                                                                                }
                                                                            } else {
                                                                                view = Up.g(viewGroup, R.layout.widget_music_2x2, viewGroup, false);
                                                                            }
                                                                        } else {
                                                                            view = Up.g(viewGroup, R.layout.widget_suggestion_2x4, viewGroup, false);
                                                                        }
                                                                    } else {
                                                                        view = Up.g(viewGroup, R.layout.widget_suggestion_2x2, viewGroup, false);
                                                                    }
                                                                } else {
                                                                    view = Up.g(viewGroup, R.layout.widget_battery_4x2, viewGroup, false);
                                                                }
                                                            } else {
                                                                view = Up.g(viewGroup, R.layout.widget_battery_2x2, viewGroup, false);
                                                            }
                                                        } else {
                                                            view = Up.g(viewGroup, R.layout.widget_favorite_contact_2x4, viewGroup, false);
                                                        }
                                                    } else {
                                                        view = Up.g(viewGroup, R.layout.widget_calendar_2x4, viewGroup, false);
                                                    }
                                                } else {
                                                    view = Up.g(viewGroup, R.layout.widget_calendar_2x2, viewGroup, false);
                                                }
                                            } else {
                                                view = Up.g(viewGroup, R.layout.widget_photo_4x2, viewGroup, false);
                                            }
                                        } else {
                                            view = Up.g(viewGroup, R.layout.widget_photo_2x2, viewGroup, false);
                                        }
                                    } else {
                                        view = Up.g(viewGroup, R.layout.widget_world_clock_4x2, viewGroup, false);
                                    }
                                } else {
                                    view = Up.g(viewGroup, R.layout.edit_widget_button, viewGroup, false);
                                }
                            } else {
                                view = Up.g(viewGroup, R.layout.widget_analog_clock_2x2, viewGroup, false);
                            }
                        } else {
                            view = Up.g(viewGroup, R.layout.widget_digital_clock_2x2, viewGroup, false);
                        }
                    } else {
                        view = Up.g(viewGroup, R.layout.widget_clock_2x4, viewGroup, false);
                    }
                } else {
                    view = Up.g(viewGroup, R.layout.widget_clock_2x2, viewGroup, false);
                }
            } else {
                view = Up.g(viewGroup, R.layout.widget_weather_2x4, viewGroup, false);
            }
        } else {
            view = Up.g(viewGroup, R.layout.widget_weather_2x2, viewGroup, false);
        }
        if (view != null) {
            r0.j0 j0Var = (r0.j0) view.getLayoutParams();
            r0.j0 j0Var2 = j0Var;
            if (j0Var == null) {
                j0Var2 = new C2058M(-1, -2);
            }
            if (i6 == 100 || i6 % 10 == 1) {
                z5 = true;
            }
            j0Var2.f23763f = z5;
            view.setLayoutParams(j0Var2);
        }
        if (i6 == 100 && view != null) {
            return new e0(view);
        }
        return new C2011f(this, view);
    }

    @Override // r0.AbstractC2049D
    public final void m() {
        this.f23453p = null;
    }

    @Override // r0.AbstractC2049D
    public final void o(e0 e0Var) {
        ViewOnClickListenerC1988d viewOnClickListenerC1988d;
        if ((e0Var instanceof C2011f) && (viewOnClickListenerC1988d = this.f23451n) != null) {
            if (viewOnClickListenerC1988d.f23322C) {
                ((C2011f) e0Var).H();
            } else {
                ((C2011f) e0Var).F();
            }
        }
    }

    @Override // r0.AbstractC2049D
    public final void p(e0 e0Var) {
        if (e0Var instanceof C2011f) {
            ((C2011f) e0Var).F();
        }
    }

    @Override // r0.AbstractC2049D
    public final void q(e0 e0Var) {
        if (e0Var instanceof C2011f) {
            ((C2011f) e0Var).F();
        }
    }

    public final RecyclerView s() {
        RecyclerView recyclerView = this.f23453p;
        if (recyclerView != null) {
            return recyclerView;
        }
        ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.f23451n;
        if (viewOnClickListenerC1988d != null) {
            return (RecyclerView) viewOnClickListenerC1988d.findViewById(R.id.recycler_view_list_widget);
        }
        return null;
    }

    public final void t() {
        RecyclerView s4 = s();
        if (s4 != null && s4.X()) {
            s4.post(new B3.l(27, this));
            return;
        }
        try {
            f();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final void u(int i6) {
        if (i6 >= 0 && i6 < this.f23452o.size()) {
            RecyclerView s4 = s();
            if (s4 != null && s4.X()) {
                s4.post(new RunnableC2008c(this, i6, 1));
                return;
            }
            try {
                this.f23586k.e(i6, 1);
            } catch (Exception e) {
                e.getMessage();
                t();
            }
        }
    }

    public final void v(int i6) {
        if (i6 >= 0) {
            ArrayList arrayList = this.f23452o;
            if (i6 < arrayList.size()) {
                RecyclerView s4 = s();
                if (s4 != null && s4.X()) {
                    s4.post(new RunnableC2008c(this, i6, 0));
                    return;
                }
                try {
                    arrayList.remove(i6);
                    h(i6);
                    this.f23586k.d(i6, c() - i6, null);
                } catch (Exception e) {
                    e.getMessage();
                    t();
                }
            }
        }
    }

    public final void w(ArrayList arrayList) {
        RecyclerView s4 = s();
        if (s4 != null && s4.X()) {
            s4.post(new RunnableC2009d(0, this, arrayList));
            return;
        }
        ArrayList arrayList2 = this.f23452o;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        t();
    }
}

package androidx.constraintlayout.motion.widget;

import B1.C0031n;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import com.google.android.renderscript.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;
import v.C2162e;

/* loaded from: classes.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public int f5399a;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public final C0183g f5403f;
    public final androidx.constraintlayout.widget.k g;

    /* renamed from: j, reason: collision with root package name */
    public int f5406j;

    /* renamed from: k, reason: collision with root package name */
    public String f5407k;

    /* renamed from: o, reason: collision with root package name */
    public final Context f5411o;

    /* renamed from: b, reason: collision with root package name */
    public int f5400b = -1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f5401c = false;

    /* renamed from: d, reason: collision with root package name */
    public int f5402d = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f5404h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f5405i = -1;

    /* renamed from: l, reason: collision with root package name */
    public int f5408l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f5409m = null;

    /* renamed from: n, reason: collision with root package name */
    public int f5410n = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f5412p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f5413q = -1;

    /* renamed from: r, reason: collision with root package name */
    public int f5414r = -1;

    /* renamed from: s, reason: collision with root package name */
    public int f5415s = -1;

    /* renamed from: t, reason: collision with root package name */
    public int f5416t = -1;

    /* renamed from: u, reason: collision with root package name */
    public int f5417u = -1;

    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x004a. Please report as an issue. */
    public G(Context context, XmlResourceParser xmlResourceParser) {
        char c6;
        this.f5411o = context;
        try {
            int eventType = xmlResourceParser.getEventType();
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType != 3) {
                        continue;
                    } else if ("ViewTransition".equals(xmlResourceParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (name.equals("ConstraintOverride")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 366511058:
                            if (name.equals("CustomMethod")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 1791837707:
                            if (name.equals("CustomAttribute")) {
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
                                if (c6 != 3 && c6 != 4) {
                                    StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
                                    stackTraceElement.getFileName();
                                    stackTraceElement.getLineNumber();
                                    stackTraceElement.getMethodName();
                                    xmlResourceParser.getLineNumber();
                                } else {
                                    androidx.constraintlayout.widget.a.d(context, xmlResourceParser, this.g.g);
                                }
                            } else {
                                this.g = androidx.constraintlayout.widget.p.d(context, xmlResourceParser);
                            }
                        } else {
                            this.f5403f = new C0183g(context, xmlResourceParser);
                        }
                    } else {
                        d(context, xmlResourceParser);
                    }
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r11v4, types: [androidx.constraintlayout.motion.widget.g, java.lang.Object] */
    public final void a(C0031n c0031n, MotionLayout motionLayout, int i6, androidx.constraintlayout.widget.p pVar, View... viewArr) {
        Interpolator loadInterpolator;
        Interpolator interpolator;
        if (this.f5401c) {
            return;
        }
        int i7 = this.e;
        C0183g c0183g = this.f5403f;
        if (i7 == 2) {
            View view = viewArr[0];
            p pVar2 = new p(view);
            A a6 = pVar2.f5529f;
            a6.f5307m = 0.0f;
            a6.f5308n = 0.0f;
            pVar2.f5524H = true;
            a6.d(view.getX(), view.getY(), view.getWidth(), view.getHeight());
            pVar2.g.d(view.getX(), view.getY(), view.getWidth(), view.getHeight());
            n nVar = pVar2.f5530h;
            nVar.getClass();
            view.getX();
            view.getY();
            view.getWidth();
            view.getHeight();
            nVar.b(view);
            n nVar2 = pVar2.f5531i;
            nVar2.getClass();
            view.getX();
            view.getY();
            view.getWidth();
            view.getHeight();
            nVar2.b(view);
            ArrayList arrayList = (ArrayList) c0183g.f5455a.get(-1);
            if (arrayList != null) {
                pVar2.f5545w.addAll(arrayList);
            }
            pVar2.h(motionLayout.getWidth(), motionLayout.getHeight(), System.nanoTime());
            int i8 = this.f5404h;
            int i9 = this.f5405i;
            int i10 = this.f5400b;
            Context context = motionLayout.getContext();
            int i11 = this.f5408l;
            if (i11 != -2) {
                if (i11 != -1) {
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 4) {
                                    if (i11 != 5) {
                                        if (i11 != 6) {
                                            loadInterpolator = null;
                                        } else {
                                            loadInterpolator = new AnticipateInterpolator();
                                        }
                                    } else {
                                        loadInterpolator = new OvershootInterpolator();
                                    }
                                } else {
                                    loadInterpolator = new BounceInterpolator();
                                }
                            } else {
                                loadInterpolator = new DecelerateInterpolator();
                            }
                        } else {
                            loadInterpolator = new AccelerateInterpolator();
                        }
                    } else {
                        loadInterpolator = new AccelerateDecelerateInterpolator();
                    }
                } else {
                    interpolator = new o(C2162e.c(this.f5409m), 2);
                    new F(c0031n, pVar2, i8, i9, i10, interpolator, this.f5412p, this.f5413q);
                    return;
                }
            } else {
                loadInterpolator = AnimationUtils.loadInterpolator(context, this.f5410n);
            }
            interpolator = loadInterpolator;
            new F(c0031n, pVar2, i8, i9, i10, interpolator, this.f5412p, this.f5413q);
            return;
        }
        androidx.constraintlayout.widget.k kVar = this.g;
        if (i7 == 1) {
            for (int i12 : motionLayout.getConstraintSetIds()) {
                if (i12 != i6) {
                    androidx.constraintlayout.widget.p constraintSet = motionLayout.getConstraintSet(i12);
                    for (View view2 : viewArr) {
                        androidx.constraintlayout.widget.k k5 = constraintSet.k(view2.getId());
                        if (kVar != null) {
                            androidx.constraintlayout.widget.j jVar = kVar.f5716h;
                            if (jVar != null) {
                                jVar.e(k5);
                            }
                            k5.g.putAll(kVar.g);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.p pVar3 = new androidx.constraintlayout.widget.p();
        pVar3.f(pVar);
        for (View view3 : viewArr) {
            androidx.constraintlayout.widget.k k6 = pVar3.k(view3.getId());
            if (kVar != null) {
                androidx.constraintlayout.widget.j jVar2 = kVar.f5716h;
                if (jVar2 != null) {
                    jVar2.e(k6);
                }
                k6.g.putAll(kVar.g);
            }
        }
        motionLayout.updateState(i6, pVar3);
        motionLayout.updateState(R.id.view_transition, pVar);
        motionLayout.setState(R.id.view_transition, -1, -1);
        C c6 = new C(motionLayout.mScene, i6);
        for (View view4 : viewArr) {
            int i13 = this.f5404h;
            if (i13 != -1) {
                c6.f5329h = Math.max(i13, 8);
            }
            c6.f5337p = this.f5402d;
            int i14 = this.f5408l;
            String str = this.f5409m;
            int i15 = this.f5410n;
            c6.e = i14;
            c6.f5328f = str;
            c6.g = i15;
            int id = view4.getId();
            if (c0183g != null) {
                ArrayList arrayList2 = (ArrayList) c0183g.f5455a.get(-1);
                ?? obj = new Object();
                obj.f5455a = new HashMap();
                int size = arrayList2.size();
                int i16 = 0;
                while (i16 < size) {
                    Object obj2 = arrayList2.get(i16);
                    i16++;
                    AbstractC0178b clone = ((AbstractC0178b) obj2).clone();
                    clone.f5419b = id;
                    obj.b(clone);
                }
                c6.f5332k.add(obj);
            }
        }
        motionLayout.setTransition(c6);
        motionLayout.transitionToEnd(new B3.t(5, this, viewArr));
    }

    public final boolean b(View view) {
        boolean z5;
        boolean z6;
        int i6 = this.f5414r;
        if (i6 == -1 || view.getTag(i6) != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i7 = this.f5415s;
        if (i7 == -1 || view.getTag(i7) == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z5 || !z6) {
            return false;
        }
        return true;
    }

    public final boolean c(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f5406j == -1 && this.f5407k == null) || !b(view)) {
            return false;
        }
        if (view.getId() == this.f5406j) {
            return true;
        }
        if (this.f5407k == null || !(view.getLayoutParams() instanceof androidx.constraintlayout.widget.d) || (str = ((androidx.constraintlayout.widget.d) view.getLayoutParams()).f5641Y) == null || !str.matches(this.f5407k)) {
            return false;
        }
        return true;
    }

    public final void d(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.t.f5840w);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == 0) {
                this.f5399a = obtainStyledAttributes.getResourceId(index, this.f5399a);
            } else if (index == 8) {
                if (MotionLayout.IS_IN_EDIT_MODE) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, this.f5406j);
                    this.f5406j = resourceId;
                    if (resourceId == -1) {
                        this.f5407k = obtainStyledAttributes.getString(index);
                    }
                } else if (obtainStyledAttributes.peekValue(index).type == 3) {
                    this.f5407k = obtainStyledAttributes.getString(index);
                } else {
                    this.f5406j = obtainStyledAttributes.getResourceId(index, this.f5406j);
                }
            } else if (index == 9) {
                this.f5400b = obtainStyledAttributes.getInt(index, this.f5400b);
            } else if (index == 12) {
                this.f5401c = obtainStyledAttributes.getBoolean(index, this.f5401c);
            } else if (index == 10) {
                this.f5402d = obtainStyledAttributes.getInt(index, this.f5402d);
            } else if (index == 4) {
                this.f5404h = obtainStyledAttributes.getInt(index, this.f5404h);
            } else if (index == 13) {
                this.f5405i = obtainStyledAttributes.getInt(index, this.f5405i);
            } else if (index == 14) {
                this.e = obtainStyledAttributes.getInt(index, this.e);
            } else if (index == 7) {
                int i7 = obtainStyledAttributes.peekValue(index).type;
                if (i7 == 1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, -1);
                    this.f5410n = resourceId2;
                    if (resourceId2 != -1) {
                        this.f5408l = -2;
                    }
                } else if (i7 == 3) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f5409m = string;
                    if (string != null && string.indexOf("/") > 0) {
                        this.f5410n = obtainStyledAttributes.getResourceId(index, -1);
                        this.f5408l = -2;
                    } else {
                        this.f5408l = -1;
                    }
                } else {
                    this.f5408l = obtainStyledAttributes.getInteger(index, this.f5408l);
                }
            } else if (index == 11) {
                this.f5412p = obtainStyledAttributes.getResourceId(index, this.f5412p);
            } else if (index == 3) {
                this.f5413q = obtainStyledAttributes.getResourceId(index, this.f5413q);
            } else if (index == 6) {
                this.f5414r = obtainStyledAttributes.getResourceId(index, this.f5414r);
            } else if (index == 5) {
                this.f5415s = obtainStyledAttributes.getResourceId(index, this.f5415s);
            } else if (index == 2) {
                this.f5417u = obtainStyledAttributes.getResourceId(index, this.f5417u);
            } else if (index == 1) {
                this.f5416t = obtainStyledAttributes.getInteger(index, this.f5416t);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final String toString() {
        return "ViewTransition(" + com.bumptech.glide.d.u(this.f5411o, this.f5399a) + ")";
    }
}

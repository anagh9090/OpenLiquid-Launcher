package androidx.constraintlayout.motion.widget;

import B1.C0031n;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.Barrier;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import v.C2162e;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public final MotionLayout f5340a;

    /* renamed from: b, reason: collision with root package name */
    public final E1.h f5341b;

    /* renamed from: c, reason: collision with root package name */
    public C f5342c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f5343d = false;
    public final ArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public final C f5344f;
    public final ArrayList g;

    /* renamed from: h, reason: collision with root package name */
    public final SparseArray f5345h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f5346i;

    /* renamed from: j, reason: collision with root package name */
    public final SparseIntArray f5347j;

    /* renamed from: k, reason: collision with root package name */
    public int f5348k;

    /* renamed from: l, reason: collision with root package name */
    public int f5349l;

    /* renamed from: m, reason: collision with root package name */
    public MotionEvent f5350m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f5351n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5352o;

    /* renamed from: p, reason: collision with root package name */
    public v f5353p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5354q;

    /* renamed from: r, reason: collision with root package name */
    public final C0031n f5355r;

    /* renamed from: s, reason: collision with root package name */
    public float f5356s;

    /* renamed from: t, reason: collision with root package name */
    public float f5357t;

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0063. Please report as an issue. */
    public D(Context context, MotionLayout motionLayout, int i6) {
        int eventType;
        C c6;
        this.f5341b = null;
        this.f5342c = null;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f5344f = null;
        this.g = new ArrayList();
        this.f5345h = new SparseArray();
        this.f5346i = new HashMap();
        this.f5347j = new SparseIntArray();
        this.f5348k = 400;
        this.f5349l = 0;
        this.f5351n = false;
        this.f5352o = false;
        this.f5340a = motionLayout;
        this.f5355r = new C0031n(motionLayout);
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            eventType = xml.getEventType();
            c6 = null;
        } catch (IOException | XmlPullParserException unused) {
        }
        while (true) {
            char c7 = 1;
            if (eventType != 1) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c7 = 5;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                c7 = '\b';
                                break;
                            }
                            c7 = 65535;
                            break;
                        case -687739768:
                            if (name.equals("Include")) {
                                c7 = 7;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                c7 = '\t';
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 312750793:
                            if (name.equals("OnClick")) {
                                c7 = 3;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                c7 = 2;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                c7 = 0;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c7 = 4;
                                break;
                            }
                            c7 = 65535;
                            break;
                        case 1942574248:
                            if (name.equals("include")) {
                                c7 = 6;
                                break;
                            }
                            c7 = 65535;
                            break;
                        default:
                            c7 = 65535;
                            break;
                    }
                    MotionLayout motionLayout2 = this.f5340a;
                    switch (c7) {
                        case 0:
                            m(context, xml);
                            break;
                        case 1:
                            c6 = new C(this, context, xml);
                            arrayList.add(c6);
                            if (this.f5342c == null && !c6.f5325b) {
                                this.f5342c = c6;
                                E e = c6.f5333l;
                                if (e != null) {
                                    e.c(this.f5354q);
                                }
                            }
                            if (!c6.f5325b) {
                                break;
                            } else {
                                if (c6.f5326c == -1) {
                                    this.f5344f = c6;
                                } else {
                                    this.g.add(c6);
                                }
                                arrayList.remove(c6);
                                break;
                            }
                            break;
                        case 2:
                            if (c6 == null) {
                                context.getResources().getResourceEntryName(i6);
                                xml.getLineNumber();
                            }
                            if (c6 == null) {
                                break;
                            } else {
                                c6.f5333l = new E(context, motionLayout2, xml);
                                break;
                            }
                        case 3:
                            if (c6 != null && !motionLayout2.isInEditMode()) {
                                c6.f5334m.add(new B(context, c6, xml));
                                break;
                            }
                            break;
                        case 4:
                            this.f5341b = new E1.h(context, xml);
                            break;
                        case 5:
                            j(context, xml);
                            break;
                        case 6:
                        case 7:
                            l(context, xml);
                            break;
                        case '\b':
                            C0183g c0183g = new C0183g(context, xml);
                            if (c6 == null) {
                                break;
                            } else {
                                c6.f5332k.add(c0183g);
                                break;
                            }
                        case '\t':
                            G g = new G(context, xml);
                            C0031n c0031n = this.f5355r;
                            ((ArrayList) c0031n.f430m).add(g);
                            c0031n.f431n = null;
                            int i7 = g.f5400b;
                            if (i7 == 4) {
                                C0031n.j(g);
                                break;
                            } else if (i7 != 5) {
                                break;
                            } else {
                                C0031n.j(g);
                                break;
                            }
                    }
                }
                eventType = xml.next();
            } else {
                this.f5345h.put(R.id.motion_base, new androidx.constraintlayout.widget.p());
                this.f5346i.put("motion_base", Integer.valueOf(R.id.motion_base));
                return;
            }
        }
    }

    public static int d(Context context, String str) {
        int i6;
        if (str.contains("/")) {
            i6 = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            i6 = -1;
        }
        if (i6 == -1 && str.length() > 1) {
            return Integer.parseInt(str.substring(1));
        }
        return i6;
    }

    public final boolean a(int i6, MotionLayout motionLayout) {
        C c6;
        if (this.f5353p == null && !this.f5343d) {
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                C c7 = (C) obj;
                int i8 = c7.f5335n;
                if (i8 != 0 && ((c6 = this.f5342c) != c7 || (c6.f5339r & 2) == 0)) {
                    int i9 = c7.f5327d;
                    z zVar = z.f5581n;
                    z zVar2 = z.f5580m;
                    z zVar3 = z.f5579l;
                    if (i6 == i9 && (i8 == 4 || i8 == 2)) {
                        motionLayout.setState(zVar);
                        motionLayout.setTransition(c7);
                        if (c7.f5335n == 4) {
                            motionLayout.transitionToEnd();
                            motionLayout.setState(zVar3);
                            motionLayout.setState(zVar2);
                            return true;
                        }
                        motionLayout.setProgress(1.0f);
                        motionLayout.evaluate(true);
                        motionLayout.setState(zVar3);
                        motionLayout.setState(zVar2);
                        motionLayout.setState(zVar);
                        motionLayout.onNewStateAttachHandlers();
                        return true;
                    }
                    if (i6 == c7.f5326c && (i8 == 3 || i8 == 1)) {
                        motionLayout.setState(zVar);
                        motionLayout.setTransition(c7);
                        if (c7.f5335n == 3) {
                            motionLayout.transitionToStart();
                            motionLayout.setState(zVar3);
                            motionLayout.setState(zVar2);
                            return true;
                        }
                        motionLayout.setProgress(0.0f);
                        motionLayout.evaluate(true);
                        motionLayout.setState(zVar3);
                        motionLayout.setState(zVar2);
                        motionLayout.setState(zVar);
                        motionLayout.onNewStateAttachHandlers();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final androidx.constraintlayout.widget.p b(int i6) {
        int m5;
        E1.h hVar = this.f5341b;
        if (hVar != null && (m5 = hVar.m(i6)) != -1) {
            i6 = m5;
        }
        SparseArray sparseArray = this.f5345h;
        if (sparseArray.get(i6) == null) {
            com.bumptech.glide.d.u(this.f5340a.getContext(), i6);
            return (androidx.constraintlayout.widget.p) sparseArray.get(sparseArray.keyAt(0));
        }
        return (androidx.constraintlayout.widget.p) sparseArray.get(i6);
    }

    public final int c() {
        C c6 = this.f5342c;
        if (c6 != null) {
            return c6.f5329h;
        }
        return this.f5348k;
    }

    public final Interpolator e() {
        C c6 = this.f5342c;
        int i6 = c6.e;
        if (i6 != -2) {
            if (i6 != -1) {
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 4) {
                                if (i6 != 5) {
                                    if (i6 != 6) {
                                        return null;
                                    }
                                    return new AnticipateInterpolator();
                                }
                                return new OvershootInterpolator();
                            }
                            return new BounceInterpolator();
                        }
                        return new DecelerateInterpolator();
                    }
                    return new AccelerateInterpolator();
                }
                return new AccelerateDecelerateInterpolator();
            }
            return new o(C2162e.c(c6.f5328f), 1);
        }
        return AnimationUtils.loadInterpolator(this.f5340a.getContext(), this.f5342c.g);
    }

    public final void f(p pVar) {
        C c6 = this.f5342c;
        int i6 = 0;
        if (c6 == null) {
            C c7 = this.f5344f;
            if (c7 != null) {
                ArrayList arrayList = c7.f5332k;
                int size = arrayList.size();
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((C0183g) obj).a(pVar);
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = c6.f5332k;
        int size2 = arrayList2.size();
        while (i6 < size2) {
            Object obj2 = arrayList2.get(i6);
            i6++;
            ((C0183g) obj2).a(pVar);
        }
    }

    public final float g() {
        E e;
        C c6 = this.f5342c;
        if (c6 != null && (e = c6.f5333l) != null) {
            return e.f5381t;
        }
        return 0.0f;
    }

    public final int h() {
        C c6 = this.f5342c;
        if (c6 == null) {
            return -1;
        }
        return c6.f5327d;
    }

    public final ArrayList i(int i6) {
        int m5;
        E1.h hVar = this.f5341b;
        if (hVar != null && (m5 = hVar.m(i6)) != -1) {
            i6 = m5;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList2.get(i7);
            i7++;
            C c6 = (C) obj;
            if (c6.f5327d == i6 || c6.f5326c == i6) {
                arrayList.add(c6);
            }
        }
        return arrayList;
    }

    public final int j(Context context, XmlResourceParser xmlResourceParser) {
        char c6;
        char c7;
        androidx.constraintlayout.widget.p pVar = new androidx.constraintlayout.widget.p();
        pVar.f5819f = false;
        int attributeCount = xmlResourceParser.getAttributeCount();
        int i6 = -1;
        int i7 = -1;
        for (int i8 = 0; i8 < attributeCount; i8++) {
            String attributeName = xmlResourceParser.getAttributeName(i8);
            String attributeValue = xmlResourceParser.getAttributeValue(i8);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -1496482599:
                    if (attributeName.equals("deriveConstraintsFrom")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -1153153640:
                    if (attributeName.equals("constraintRotate")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case 973381616:
                    if (attributeName.equals("stateLabels")) {
                        c6 = 3;
                        break;
                    }
                    break;
            }
            c6 = 65535;
            switch (c6) {
                case 0:
                    i7 = d(context, attributeValue);
                    break;
                case 1:
                    try {
                        pVar.f5818d = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue.hashCode()) {
                            case -768416914:
                                if (attributeValue.equals("x_left")) {
                                    c7 = 0;
                                    break;
                                }
                                break;
                            case 3317767:
                                if (attributeValue.equals("left")) {
                                    c7 = 1;
                                    break;
                                }
                                break;
                            case 3387192:
                                if (attributeValue.equals("none")) {
                                    c7 = 2;
                                    break;
                                }
                                break;
                            case 108511772:
                                if (attributeValue.equals("right")) {
                                    c7 = 3;
                                    break;
                                }
                                break;
                            case 1954540437:
                                if (attributeValue.equals("x_right")) {
                                    c7 = 4;
                                    break;
                                }
                                break;
                        }
                        c7 = 65535;
                        switch (c7) {
                            case 0:
                                pVar.f5818d = 4;
                                break;
                            case 1:
                                pVar.f5818d = 2;
                                break;
                            case 2:
                                pVar.f5818d = 0;
                                break;
                            case 3:
                                pVar.f5818d = 1;
                                break;
                            case 4:
                                pVar.f5818d = 3;
                                break;
                        }
                    }
                    break;
                case 2:
                    i6 = d(context, attributeValue);
                    int indexOf = attributeValue.indexOf(47);
                    if (indexOf >= 0) {
                        attributeValue = attributeValue.substring(indexOf + 1);
                    }
                    this.f5346i.put(attributeValue, Integer.valueOf(i6));
                    pVar.f5815a = com.bumptech.glide.d.u(context, i6);
                    break;
                case 3:
                    pVar.f5817c = attributeValue.split(",");
                    int i9 = 0;
                    while (true) {
                        String[] strArr = pVar.f5817c;
                        if (i9 < strArr.length) {
                            strArr[i9] = strArr[i9].trim();
                            i9++;
                        }
                    }
                    break;
            }
        }
        if (i6 != -1) {
            int i10 = this.f5340a.mDebugPath;
            pVar.m(context, xmlResourceParser);
            if (i7 != -1) {
                this.f5347j.put(i6, i7);
            }
            this.f5345h.put(i6, pVar);
        }
        return i6;
    }

    public final int k(Context context, int i6) {
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return j(context, xml);
                }
            }
            return -1;
        } catch (IOException | XmlPullParserException unused) {
            return -1;
        }
    }

    public final void l(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.t.f5841x);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == 0) {
                k(context, obtainStyledAttributes.getResourceId(index, -1));
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final void m(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.t.f5831n);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == 0) {
                int i7 = obtainStyledAttributes.getInt(index, this.f5348k);
                this.f5348k = i7;
                if (i7 < 8) {
                    this.f5348k = 8;
                }
            } else if (index == 1) {
                this.f5349l = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final void n(int i6, MotionLayout motionLayout) {
        SparseArray sparseArray = this.f5345h;
        androidx.constraintlayout.widget.p pVar = (androidx.constraintlayout.widget.p) sparseArray.get(i6);
        pVar.f5816b = pVar.f5815a;
        int i7 = this.f5347j.get(i6);
        HashMap hashMap = pVar.g;
        if (i7 > 0) {
            n(i7, motionLayout);
            androidx.constraintlayout.widget.p pVar2 = (androidx.constraintlayout.widget.p) sparseArray.get(i7);
            if (pVar2 == null) {
                com.bumptech.glide.d.u(this.f5340a.getContext(), i7);
                return;
            }
            pVar.f5816b += "/" + pVar2.f5816b;
            HashMap hashMap2 = pVar2.g;
            for (Integer num : hashMap2.keySet()) {
                num.getClass();
                androidx.constraintlayout.widget.k kVar = (androidx.constraintlayout.widget.k) hashMap2.get(num);
                if (!hashMap.containsKey(num)) {
                    hashMap.put(num, new androidx.constraintlayout.widget.k());
                }
                androidx.constraintlayout.widget.k kVar2 = (androidx.constraintlayout.widget.k) hashMap.get(num);
                if (kVar2 != null) {
                    androidx.constraintlayout.widget.l lVar = kVar2.e;
                    if (!lVar.f5746b) {
                        lVar.a(kVar.e);
                    }
                    androidx.constraintlayout.widget.n nVar = kVar2.f5713c;
                    if (!nVar.f5795a) {
                        androidx.constraintlayout.widget.n nVar2 = kVar.f5713c;
                        nVar.f5795a = nVar2.f5795a;
                        nVar.f5796b = nVar2.f5796b;
                        nVar.f5798d = nVar2.f5798d;
                        nVar.e = nVar2.e;
                        nVar.f5797c = nVar2.f5797c;
                    }
                    androidx.constraintlayout.widget.o oVar = kVar2.f5715f;
                    if (!oVar.f5800a) {
                        oVar.a(kVar.f5715f);
                    }
                    androidx.constraintlayout.widget.m mVar = kVar2.f5714d;
                    if (!mVar.f5784a) {
                        mVar.a(kVar.f5714d);
                    }
                    for (String str : kVar.g.keySet()) {
                        if (!kVar2.g.containsKey(str)) {
                            kVar2.g.put(str, (androidx.constraintlayout.widget.a) kVar.g.get(str));
                        }
                    }
                }
            }
        } else {
            pVar.f5816b = Up.q(new StringBuilder(), pVar.f5816b, "  layout");
            int childCount = motionLayout.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = motionLayout.getChildAt(i8);
                androidx.constraintlayout.widget.d dVar = (androidx.constraintlayout.widget.d) childAt.getLayoutParams();
                int id = childAt.getId();
                if (pVar.f5819f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (!hashMap.containsKey(Integer.valueOf(id))) {
                    hashMap.put(Integer.valueOf(id), new androidx.constraintlayout.widget.k());
                }
                androidx.constraintlayout.widget.k kVar3 = (androidx.constraintlayout.widget.k) hashMap.get(Integer.valueOf(id));
                if (kVar3 != null) {
                    androidx.constraintlayout.widget.l lVar2 = kVar3.e;
                    if (!lVar2.f5746b) {
                        androidx.constraintlayout.widget.k.a(kVar3, id, dVar);
                        if (childAt instanceof androidx.constraintlayout.widget.b) {
                            lVar2.f5760j0 = ((androidx.constraintlayout.widget.b) childAt).getReferencedIds();
                            if (childAt instanceof Barrier) {
                                Barrier barrier = (Barrier) childAt;
                                lVar2.f5770o0 = barrier.getAllowsGoneWidget();
                                lVar2.f5754g0 = barrier.getType();
                                lVar2.f5756h0 = barrier.getMargin();
                            }
                        }
                        lVar2.f5746b = true;
                    }
                    androidx.constraintlayout.widget.n nVar3 = kVar3.f5713c;
                    if (!nVar3.f5795a) {
                        nVar3.f5796b = childAt.getVisibility();
                        nVar3.f5798d = childAt.getAlpha();
                        nVar3.f5795a = true;
                    }
                    androidx.constraintlayout.widget.o oVar2 = kVar3.f5715f;
                    if (!oVar2.f5800a) {
                        oVar2.f5800a = true;
                        oVar2.f5801b = childAt.getRotation();
                        oVar2.f5802c = childAt.getRotationX();
                        oVar2.f5803d = childAt.getRotationY();
                        oVar2.e = childAt.getScaleX();
                        oVar2.f5804f = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (pivotX != 0.0d || pivotY != 0.0d) {
                            oVar2.g = pivotX;
                            oVar2.f5805h = pivotY;
                        }
                        oVar2.f5807j = childAt.getTranslationX();
                        oVar2.f5808k = childAt.getTranslationY();
                        oVar2.f5809l = childAt.getTranslationZ();
                        if (oVar2.f5810m) {
                            oVar2.f5811n = childAt.getElevation();
                        }
                    }
                }
            }
        }
        for (androidx.constraintlayout.widget.k kVar4 : hashMap.values()) {
            if (kVar4.f5716h != null) {
                if (kVar4.f5712b == null) {
                    kVar4.f5716h.e(pVar.k(kVar4.f5711a));
                } else {
                    Iterator it = hashMap.keySet().iterator();
                    while (it.hasNext()) {
                        androidx.constraintlayout.widget.k k5 = pVar.k(((Integer) it.next()).intValue());
                        String str2 = k5.e.f5764l0;
                        if (str2 != null && kVar4.f5712b.matches(str2)) {
                            kVar4.f5716h.e(k5);
                            k5.g.putAll((HashMap) kVar4.g.clone());
                        }
                    }
                }
            }
        }
    }

    public final void o(MotionLayout motionLayout) {
        int i6 = 0;
        while (true) {
            SparseArray sparseArray = this.f5345h;
            if (i6 < sparseArray.size()) {
                int keyAt = sparseArray.keyAt(i6);
                SparseIntArray sparseIntArray = this.f5347j;
                int i7 = sparseIntArray.get(keyAt);
                int size = sparseIntArray.size();
                while (i7 > 0) {
                    if (i7 != keyAt) {
                        int i8 = size - 1;
                        if (size >= 0) {
                            i7 = sparseIntArray.get(i7);
                            size = i8;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                n(keyAt, motionLayout);
                i6++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r2 != (-1)) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(int i6, int i7) {
        int i8;
        int i9;
        E1.h hVar = this.f5341b;
        if (hVar != null) {
            i8 = hVar.m(i6);
            if (i8 == -1) {
                i8 = i6;
            }
            i9 = this.f5341b.m(i7);
        } else {
            i8 = i6;
        }
        i9 = i7;
        C c6 = this.f5342c;
        if (c6 == null || c6.f5326c != i7 || c6.f5327d != i6) {
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                C c7 = (C) obj;
                int i12 = c7.f5326c;
                if ((i12 == i9 && c7.f5327d == i8) || (i12 == i7 && c7.f5327d == i6)) {
                    this.f5342c = c7;
                    E e = c7.f5333l;
                    if (e != null) {
                        e.c(this.f5354q);
                        return;
                    }
                    return;
                }
            }
            C c8 = this.f5344f;
            ArrayList arrayList2 = this.g;
            int size2 = arrayList2.size();
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                C c9 = (C) obj2;
                if (c9.f5326c == i7) {
                    c8 = c9;
                }
            }
            C c10 = new C(this, c8);
            c10.f5327d = i8;
            c10.f5326c = i9;
            if (i8 != -1) {
                arrayList.add(c10);
            }
            this.f5342c = c10;
        }
    }

    public final boolean q() {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            if (((C) obj).f5333l != null) {
                return true;
            }
        }
        C c6 = this.f5342c;
        if (c6 == null || c6.f5333l == null) {
            return false;
        }
        return true;
    }
}

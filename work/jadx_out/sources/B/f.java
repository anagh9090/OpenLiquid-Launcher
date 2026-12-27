package B;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class f extends ViewGroup.MarginLayoutParams {

    /* renamed from: a, reason: collision with root package name */
    public c f175a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f176b;

    /* renamed from: c, reason: collision with root package name */
    public final int f177c;

    /* renamed from: d, reason: collision with root package name */
    public final int f178d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f179f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public int f180h;

    /* renamed from: i, reason: collision with root package name */
    public int f181i;

    /* renamed from: j, reason: collision with root package name */
    public int f182j;

    /* renamed from: k, reason: collision with root package name */
    public View f183k;

    /* renamed from: l, reason: collision with root package name */
    public View f184l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f185m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f186n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f187o;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f188p;

    public f() {
        super(-2, -2);
        this.f176b = false;
        this.f177c = 0;
        this.f178d = 0;
        this.e = -1;
        this.f179f = -1;
        this.g = 0;
        this.f180h = 0;
        this.f188p = new Rect();
    }

    public final boolean a(int i6) {
        if (i6 != 0) {
            if (i6 != 1) {
                return false;
            }
            return this.f186n;
        }
        return this.f185m;
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c cVar;
        this.f176b = false;
        this.f177c = 0;
        this.f178d = 0;
        this.e = -1;
        this.f179f = -1;
        this.g = 0;
        this.f180h = 0;
        this.f188p = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, A.a.f1b);
        this.f177c = obtainStyledAttributes.getInteger(0, 0);
        this.f179f = obtainStyledAttributes.getResourceId(1, -1);
        this.f178d = obtainStyledAttributes.getInteger(2, 0);
        this.e = obtainStyledAttributes.getInteger(6, -1);
        this.g = obtainStyledAttributes.getInt(5, 0);
        this.f180h = obtainStyledAttributes.getInt(4, 0);
        boolean hasValue = obtainStyledAttributes.hasValue(3);
        this.f176b = hasValue;
        if (hasValue) {
            String string = obtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f5850D;
            if (TextUtils.isEmpty(string)) {
                cVar = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f5850D;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f5852F;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f5851E);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    cVar = (c) constructor.newInstance(context, attributeSet);
                } catch (Exception e) {
                    throw new RuntimeException("Could not inflate Behavior subclass " + string, e);
                }
            }
            this.f175a = cVar;
        }
        obtainStyledAttributes.recycle();
        c cVar2 = this.f175a;
        if (cVar2 != null) {
            cVar2.c(this);
        }
    }

    public f(f fVar) {
        super((ViewGroup.MarginLayoutParams) fVar);
        this.f176b = false;
        this.f177c = 0;
        this.f178d = 0;
        this.e = -1;
        this.f179f = -1;
        this.g = 0;
        this.f180h = 0;
        this.f188p = new Rect();
    }

    public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f176b = false;
        this.f177c = 0;
        this.f178d = 0;
        this.e = -1;
        this.f179f = -1;
        this.g = 0;
        this.f180h = 0;
        this.f188p = new Rect();
    }

    public f(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f176b = false;
        this.f177c = 0;
        this.f178d = 0;
        this.e = -1;
        this.f179f = -1;
        this.g = 0;
        this.f180h = 0;
        this.f188p = new Rect();
    }
}

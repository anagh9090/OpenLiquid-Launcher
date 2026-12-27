package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import com.google.android.renderscript.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public final int f5324a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5325b;

    /* renamed from: c, reason: collision with root package name */
    public int f5326c;

    /* renamed from: d, reason: collision with root package name */
    public int f5327d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public String f5328f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f5329h;

    /* renamed from: i, reason: collision with root package name */
    public final float f5330i;

    /* renamed from: j, reason: collision with root package name */
    public final D f5331j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f5332k;

    /* renamed from: l, reason: collision with root package name */
    public E f5333l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f5334m;

    /* renamed from: n, reason: collision with root package name */
    public final int f5335n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5336o;

    /* renamed from: p, reason: collision with root package name */
    public int f5337p;

    /* renamed from: q, reason: collision with root package name */
    public final int f5338q;

    /* renamed from: r, reason: collision with root package name */
    public final int f5339r;

    public C(D d6, C c6) {
        this.f5324a = -1;
        this.f5325b = false;
        this.f5326c = -1;
        this.f5327d = -1;
        this.e = 0;
        this.f5328f = null;
        this.g = -1;
        this.f5329h = 400;
        this.f5330i = 0.0f;
        this.f5332k = new ArrayList();
        this.f5333l = null;
        this.f5334m = new ArrayList();
        this.f5335n = 0;
        this.f5336o = false;
        this.f5337p = -1;
        this.f5338q = 0;
        this.f5339r = 0;
        this.f5331j = d6;
        this.f5329h = d6.f5348k;
        if (c6 != null) {
            this.f5337p = c6.f5337p;
            this.e = c6.e;
            this.f5328f = c6.f5328f;
            this.g = c6.g;
            this.f5329h = c6.f5329h;
            this.f5332k = c6.f5332k;
            this.f5330i = c6.f5330i;
            this.f5338q = c6.f5338q;
        }
    }

    public C(D d6, int i6) {
        this.f5324a = -1;
        this.f5325b = false;
        this.f5326c = -1;
        this.f5327d = -1;
        this.e = 0;
        this.f5328f = null;
        this.g = -1;
        this.f5329h = 400;
        this.f5330i = 0.0f;
        this.f5332k = new ArrayList();
        this.f5333l = null;
        this.f5334m = new ArrayList();
        this.f5335n = 0;
        this.f5336o = false;
        this.f5337p = -1;
        this.f5338q = 0;
        this.f5339r = 0;
        this.f5324a = -1;
        this.f5331j = d6;
        this.f5327d = R.id.view_transition;
        this.f5326c = i6;
        this.f5329h = d6.f5348k;
        this.f5338q = d6.f5349l;
    }

    public C(D d6, Context context, XmlResourceParser xmlResourceParser) {
        this.f5324a = -1;
        this.f5325b = false;
        this.f5326c = -1;
        this.f5327d = -1;
        this.e = 0;
        this.f5328f = null;
        this.g = -1;
        this.f5329h = 400;
        this.f5330i = 0.0f;
        this.f5332k = new ArrayList();
        this.f5333l = null;
        this.f5334m = new ArrayList();
        this.f5335n = 0;
        this.f5336o = false;
        this.f5337p = -1;
        this.f5338q = 0;
        this.f5339r = 0;
        this.f5329h = d6.f5348k;
        this.f5338q = d6.f5349l;
        this.f5331j = d6;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.t.f5838u);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            SparseArray sparseArray = d6.f5345h;
            if (index == 2) {
                this.f5326c = obtainStyledAttributes.getResourceId(index, -1);
                String resourceTypeName = context.getResources().getResourceTypeName(this.f5326c);
                if ("layout".equals(resourceTypeName)) {
                    androidx.constraintlayout.widget.p pVar = new androidx.constraintlayout.widget.p();
                    pVar.l(context, this.f5326c);
                    sparseArray.append(this.f5326c, pVar);
                } else if ("xml".equals(resourceTypeName)) {
                    this.f5326c = d6.k(context, this.f5326c);
                }
            } else if (index == 3) {
                this.f5327d = obtainStyledAttributes.getResourceId(index, this.f5327d);
                String resourceTypeName2 = context.getResources().getResourceTypeName(this.f5327d);
                if ("layout".equals(resourceTypeName2)) {
                    androidx.constraintlayout.widget.p pVar2 = new androidx.constraintlayout.widget.p();
                    pVar2.l(context, this.f5327d);
                    sparseArray.append(this.f5327d, pVar2);
                } else if ("xml".equals(resourceTypeName2)) {
                    this.f5327d = d6.k(context, this.f5327d);
                }
            } else if (index == 6) {
                int i7 = obtainStyledAttributes.peekValue(index).type;
                if (i7 == 1) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                    this.g = resourceId;
                    if (resourceId != -1) {
                        this.e = -2;
                    }
                } else if (i7 == 3) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f5328f = string;
                    if (string != null) {
                        if (string.indexOf("/") > 0) {
                            this.g = obtainStyledAttributes.getResourceId(index, -1);
                            this.e = -2;
                        } else {
                            this.e = -1;
                        }
                    }
                } else {
                    this.e = obtainStyledAttributes.getInteger(index, this.e);
                }
            } else if (index == 4) {
                int i8 = obtainStyledAttributes.getInt(index, this.f5329h);
                this.f5329h = i8;
                if (i8 < 8) {
                    this.f5329h = 8;
                }
            } else if (index == 8) {
                this.f5330i = obtainStyledAttributes.getFloat(index, this.f5330i);
            } else if (index == 1) {
                this.f5335n = obtainStyledAttributes.getInteger(index, this.f5335n);
            } else if (index == 0) {
                this.f5324a = obtainStyledAttributes.getResourceId(index, this.f5324a);
            } else if (index == 9) {
                this.f5336o = obtainStyledAttributes.getBoolean(index, this.f5336o);
            } else if (index == 7) {
                this.f5337p = obtainStyledAttributes.getInteger(index, -1);
            } else if (index == 5) {
                this.f5338q = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == 10) {
                this.f5339r = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        if (this.f5327d == -1) {
            this.f5325b = true;
        }
        obtainStyledAttributes.recycle();
    }
}

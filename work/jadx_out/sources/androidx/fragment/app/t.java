package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import b0.AbstractC0213a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class t implements LayoutInflater.Factory2 {

    /* renamed from: k, reason: collision with root package name */
    public final B f6225k;

    public t(B b2) {
        this.f6225k = b2;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    /* JADX WARN: Type inference failed for: r11v11, types: [android.widget.FrameLayout, android.view.View, androidx.fragment.app.FragmentContainerView, android.view.ViewGroup] */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z5;
        H f6;
        View view2;
        String str2;
        boolean equals = FragmentContainerView.class.getName().equals(str);
        B b2 = this.f6225k;
        if (equals) {
            ?? frameLayout = new FrameLayout(context, attributeSet);
            frameLayout.f6057n = true;
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0213a.f6673b);
            if (classAttribute == null) {
                classAttribute = obtainStyledAttributes.getString(0);
            }
            String string = obtainStyledAttributes.getString(1);
            obtainStyledAttributes.recycle();
            int id = frameLayout.getId();
            o v5 = b2.v(id);
            if (classAttribute != null && v5 == null) {
                if (id <= 0) {
                    if (string != null) {
                        str2 = " with tag ".concat(string);
                    } else {
                        str2 = "";
                    }
                    throw new IllegalStateException(AbstractC1854a.o("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str2));
                }
                v y5 = b2.y();
                context.getClassLoader();
                o a6 = y5.a(classAttribute);
                a6.f6183N = true;
                p pVar = a6.f6173D;
                if ((pVar == null ? null : pVar.f6213k) != null) {
                    a6.f6183N = true;
                }
                C0184a c0184a = new C0184a(b2);
                c0184a.f6106o = true;
                a6.f6184O = frameLayout;
                c0184a.e(frameLayout.getId(), a6, string, 1);
                if (!c0184a.g) {
                    B b6 = c0184a.f6107p;
                    if (b6.f6019n != null && !b6.f6001A) {
                        b6.s(true);
                        c0184a.a(b6.f6003C, b6.f6004D);
                        b6.f6009b = true;
                        try {
                            b6.J(b6.f6003C, b6.f6004D);
                            b6.d();
                            b6.S();
                            if (b6.f6002B) {
                                b6.f6002B = false;
                                b6.R();
                            }
                            ((HashMap) b6.f6010c.f21498m).values().removeAll(Collections.singleton(null));
                        } catch (Throwable th) {
                            b6.d();
                            throw th;
                        }
                    }
                } else {
                    throw new IllegalStateException("This transaction is already being added to the back stack");
                }
            }
            ArrayList r5 = b2.f6010c.r();
            int size = r5.size();
            while (r1 < size) {
                Object obj = r5.get(r1);
                r1++;
                H h6 = (H) obj;
                o oVar = h6.f6073c;
                if (oVar.f6177H == frameLayout.getId() && (view2 = oVar.f6185P) != null && view2.getParent() == null) {
                    oVar.f6184O = frameLayout;
                    h6.b();
                }
            }
            return frameLayout;
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0213a.f6672a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes2.getString(0);
            }
            int resourceId = obtainStyledAttributes2.getResourceId(1, -1);
            String string2 = obtainStyledAttributes2.getString(2);
            obtainStyledAttributes2.recycle();
            if (attributeValue != null) {
                try {
                    z5 = o.class.isAssignableFrom(v.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z5 = false;
                }
                if (z5) {
                    r1 = view != null ? view.getId() : 0;
                    if (r1 == -1 && resourceId == -1 && string2 == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    o v6 = resourceId != -1 ? b2.v(resourceId) : null;
                    if (v6 == null && string2 != null) {
                        v6 = b2.w(string2);
                    }
                    if (v6 == null && r1 != -1) {
                        v6 = b2.v(r1);
                    }
                    if (v6 == null) {
                        v y6 = b2.y();
                        context.getClassLoader();
                        v6 = y6.a(attributeValue);
                        v6.f6210x = true;
                        v6.f6176G = resourceId != 0 ? resourceId : r1;
                        v6.f6177H = r1;
                        v6.f6178I = string2;
                        v6.f6211y = true;
                        v6.f6172C = b2;
                        p pVar2 = b2.f6019n;
                        v6.f6173D = pVar2;
                        FragmentActivity fragmentActivity = pVar2.f6214l;
                        v6.f6183N = true;
                        if ((pVar2 != null ? pVar2.f6213k : null) != null) {
                            v6.f6183N = true;
                        }
                        f6 = b2.a(v6);
                        if (B.A(2)) {
                            v6.toString();
                            Integer.toHexString(resourceId);
                        }
                    } else if (!v6.f6211y) {
                        v6.f6211y = true;
                        v6.f6172C = b2;
                        p pVar3 = b2.f6019n;
                        v6.f6173D = pVar3;
                        FragmentActivity fragmentActivity2 = pVar3.f6214l;
                        v6.f6183N = true;
                        if ((pVar3 != null ? pVar3.f6213k : null) != null) {
                            v6.f6183N = true;
                        }
                        f6 = b2.f(v6);
                        if (B.A(2)) {
                            v6.toString();
                            Integer.toHexString(resourceId);
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string2 + ", or parent id 0x" + Integer.toHexString(r1) + " with another fragment for " + attributeValue);
                    }
                    v6.f6184O = (ViewGroup) view;
                    f6.k();
                    f6.j();
                    View view3 = v6.f6185P;
                    if (view3 != null) {
                        if (resourceId != 0) {
                            view3.setId(resourceId);
                        }
                        if (v6.f6185P.getTag() == null) {
                            v6.f6185P.setTag(string2);
                        }
                        v6.f6185P.addOnAttachStateChangeListener(new s(this, f6));
                        return v6.f6185P;
                    }
                    throw new IllegalStateException(AbstractC1854a.o("Fragment ", attributeValue, " did not create a view."));
                }
            }
        }
        return null;
    }
}

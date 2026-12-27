package k;

import O.AbstractC0070c;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import f.AbstractC1735a;
import java.io.IOException;
import l.MenuC1884k;
import m.AbstractC1905b0;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: k.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1852h extends MenuInflater {
    public static final Class[] e;

    /* renamed from: f, reason: collision with root package name */
    public static final Class[] f21941f;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f21942a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f21943b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f21944c;

    /* renamed from: d, reason: collision with root package name */
    public Object f21945d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f21941f = clsArr;
    }

    public C1852h(Context context) {
        super(context);
        this.f21944c = context;
        Object[] objArr = {context};
        this.f21942a = objArr;
        this.f21943b = objArr;
    }

    public static Object a(Object obj) {
        if (obj instanceof Activity) {
            return obj;
        }
        if (obj instanceof ContextWrapper) {
            return a(((ContextWrapper) obj).getBaseContext());
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v58 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        ?? r42;
        int i6;
        XmlResourceParser xmlResourceParser2;
        char charAt;
        char charAt2;
        ColorStateList colorStateList;
        C1851g c1851g = new C1851g(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            r42 = 1;
            i6 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlResourceParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z5 = false;
        boolean z6 = false;
        String str = null;
        while (!z5) {
            if (eventType != r42) {
                if (eventType != i6) {
                    if (eventType == 3) {
                        String name2 = xmlResourceParser.getName();
                        if (z6 && name2.equals(str)) {
                            xmlResourceParser2 = xmlResourceParser;
                            z6 = false;
                            str = null;
                        } else if (name2.equals("group")) {
                            c1851g.f21918b = 0;
                            c1851g.f21919c = 0;
                            c1851g.f21920d = 0;
                            c1851g.e = 0;
                            c1851g.f21921f = r42;
                            c1851g.g = r42;
                        } else if (name2.equals("item")) {
                            if (!c1851g.f21922h) {
                                AbstractC0070c abstractC0070c = c1851g.f21940z;
                                if (abstractC0070c != null && abstractC0070c.a()) {
                                    c1851g.f21922h = r42;
                                    c1851g.b(c1851g.f21917a.addSubMenu(c1851g.f21918b, c1851g.f21923i, c1851g.f21924j, c1851g.f21925k).getItem());
                                } else {
                                    c1851g.f21922h = r42;
                                    c1851g.b(c1851g.f21917a.add(c1851g.f21918b, c1851g.f21923i, c1851g.f21924j, c1851g.f21925k));
                                }
                            }
                        } else if (name2.equals("menu")) {
                            xmlResourceParser2 = xmlResourceParser;
                            z5 = true;
                        }
                        eventType = xmlResourceParser2.next();
                        r42 = 1;
                        i6 = 2;
                    }
                    xmlResourceParser2 = xmlResourceParser;
                } else {
                    if (!z6) {
                        String name3 = xmlResourceParser.getName();
                        boolean equals = name3.equals("group");
                        C1852h c1852h = c1851g.f21916E;
                        if (equals) {
                            TypedArray obtainStyledAttributes = c1852h.f21944c.obtainStyledAttributes(attributeSet, AbstractC1735a.f21342q);
                            c1851g.f21918b = obtainStyledAttributes.getResourceId(r42, 0);
                            c1851g.f21919c = obtainStyledAttributes.getInt(3, 0);
                            c1851g.f21920d = obtainStyledAttributes.getInt(4, 0);
                            c1851g.e = obtainStyledAttributes.getInt(5, 0);
                            c1851g.f21921f = obtainStyledAttributes.getBoolean(2, r42);
                            c1851g.g = obtainStyledAttributes.getBoolean(0, r42);
                            obtainStyledAttributes.recycle();
                        } else if (name3.equals("item")) {
                            g2.e C2 = g2.e.C(c1852h.f21944c, attributeSet, AbstractC1735a.f21343r);
                            TypedArray typedArray = (TypedArray) C2.f21498m;
                            c1851g.f21923i = typedArray.getResourceId(2, 0);
                            c1851g.f21924j = (typedArray.getInt(5, c1851g.f21919c) & (-65536)) | (typedArray.getInt(6, c1851g.f21920d) & 65535);
                            c1851g.f21925k = typedArray.getText(7);
                            c1851g.f21926l = typedArray.getText(8);
                            c1851g.f21927m = typedArray.getResourceId(0, 0);
                            String string = typedArray.getString(9);
                            if (string == null) {
                                charAt = 0;
                            } else {
                                charAt = string.charAt(0);
                            }
                            c1851g.f21928n = charAt;
                            c1851g.f21929o = typedArray.getInt(16, 4096);
                            String string2 = typedArray.getString(10);
                            if (string2 == null) {
                                charAt2 = 0;
                            } else {
                                charAt2 = string2.charAt(0);
                            }
                            c1851g.f21930p = charAt2;
                            c1851g.f21931q = typedArray.getInt(20, 4096);
                            if (typedArray.hasValue(11)) {
                                c1851g.f21932r = typedArray.getBoolean(11, false) ? 1 : 0;
                            } else {
                                c1851g.f21932r = c1851g.e;
                            }
                            c1851g.f21933s = typedArray.getBoolean(3, false);
                            c1851g.f21934t = typedArray.getBoolean(4, c1851g.f21921f);
                            c1851g.f21935u = typedArray.getBoolean(1, c1851g.g);
                            c1851g.f21936v = typedArray.getInt(21, -1);
                            c1851g.f21939y = typedArray.getString(12);
                            c1851g.f21937w = typedArray.getResourceId(13, 0);
                            c1851g.f21938x = typedArray.getString(15);
                            String string3 = typedArray.getString(14);
                            if (string3 != null && c1851g.f21937w == 0 && c1851g.f21938x == null) {
                                c1851g.f21940z = (AbstractC0070c) c1851g.a(string3, f21941f, c1852h.f21943b);
                            } else {
                                c1851g.f21940z = null;
                            }
                            c1851g.f21912A = typedArray.getText(17);
                            c1851g.f21913B = typedArray.getText(22);
                            if (typedArray.hasValue(19)) {
                                c1851g.f21915D = AbstractC1905b0.d(typedArray.getInt(19, -1), c1851g.f21915D);
                                colorStateList = null;
                            } else {
                                colorStateList = null;
                                c1851g.f21915D = null;
                            }
                            if (typedArray.hasValue(18)) {
                                c1851g.f21914C = C2.s(18);
                            } else {
                                c1851g.f21914C = colorStateList;
                            }
                            C2.G();
                            c1851g.f21922h = false;
                            xmlResourceParser2 = xmlResourceParser;
                        } else {
                            if (name3.equals("menu")) {
                                c1851g.f21922h = true;
                                SubMenu addSubMenu = c1851g.f21917a.addSubMenu(c1851g.f21918b, c1851g.f21923i, c1851g.f21924j, c1851g.f21925k);
                                c1851g.b(addSubMenu.getItem());
                                xmlResourceParser2 = xmlResourceParser;
                                b(xmlResourceParser2, attributeSet, addSubMenu);
                            } else {
                                xmlResourceParser2 = xmlResourceParser;
                                str = name3;
                                z6 = true;
                            }
                            eventType = xmlResourceParser2.next();
                            r42 = 1;
                            i6 = 2;
                        }
                    }
                    xmlResourceParser2 = xmlResourceParser;
                }
                eventType = xmlResourceParser2.next();
                r42 = 1;
                i6 = 2;
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i6, Menu menu) {
        if (!(menu instanceof MenuC1884k)) {
            super.inflate(i6, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f21944c.getResources().getLayout(i6);
                    b(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                    xmlResourceParser.close();
                } catch (IOException e4) {
                    throw new InflateException("Error inflating menu XML", e4);
                }
            } catch (XmlPullParserException e6) {
                throw new InflateException("Error inflating menu XML", e6);
            }
        } catch (Throwable th) {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}

package h;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import i.AbstractC1818b;
import i.AbstractC1819c;
import m.C1935q0;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: h.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1778e extends AbstractC1779f implements I.b {

    /* renamed from: A, reason: collision with root package name */
    public e2.e f21568A;

    /* renamed from: B, reason: collision with root package name */
    public int f21569B;

    /* renamed from: C, reason: collision with root package name */
    public int f21570C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f21571D;

    /* renamed from: x, reason: collision with root package name */
    public C1775b f21572x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f21573y;

    /* renamed from: z, reason: collision with root package name */
    public C1775b f21574z;

    public C1778e(C1775b c1775b, Resources resources) {
        this.f21580o = 255;
        this.f21582q = -1;
        this.f21569B = -1;
        this.f21570C = -1;
        d(new C1775b(c1775b, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0272, code lost:
    
        r5.onStateChange(r5.getState());
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0279, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f9, code lost:
    
        if (r6 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fb, code lost:
    
        r6 = r26.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0100, code lost:
    
        if (r6 != 4) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0104, code lost:
    
        if (r6 != 2) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0110, code lost:
    
        if (r26.getName().equals("vector") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0112, code lost:
    
        r6 = new C0.q();
        r6.inflate(r1, r26, r27, r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x011b, code lost:
    
        r6 = i.AbstractC1818b.a(r25, r26, r27, r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0138, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r26.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0139, code lost:
    
        if (r6 == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x013b, code lost:
    
        r9 = r5.f21574z;
        r6 = r9.a(r6);
        r9.f21536H[r6] = r8;
        r9.f21538J.e(r6, java.lang.Integer.valueOf(r15));
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x016d, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r26.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1778e e(Context context, Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        Drawable drawable;
        long j6;
        int next;
        Drawable drawable2;
        Context context2 = context;
        Resources resources2 = resources;
        String name = xmlResourceParser.getName();
        if (name.equals("animated-selector")) {
            C1778e c1778e = new C1778e(null, null);
            TypedArray h6 = G.b.h(resources2, theme, attributeSet, AbstractC1819c.f21822a);
            int i6 = 1;
            c1778e.setVisible(h6.getBoolean(1, true), true);
            C1775b c1775b = c1778e.f21574z;
            c1775b.f21542d |= AbstractC1818b.b(h6);
            int i7 = 2;
            c1775b.f21545i = h6.getBoolean(2, c1775b.f21545i);
            int i8 = 3;
            c1775b.f21548l = h6.getBoolean(3, c1775b.f21548l);
            c1775b.f21561y = h6.getInt(4, c1775b.f21561y);
            c1775b.f21562z = h6.getInt(5, c1775b.f21562z);
            boolean z5 = false;
            c1778e.setDither(h6.getBoolean(0, c1775b.f21559w));
            C1775b c1775b2 = c1778e.f21576k;
            if (resources2 != null) {
                c1775b2.f21540b = resources2;
                int i9 = resources2.getDisplayMetrics().densityDpi;
                if (i9 == 0) {
                    i9 = 160;
                }
                int i10 = c1775b2.f21541c;
                c1775b2.f21541c = i9;
                if (i10 != i9) {
                    c1775b2.f21549m = false;
                    c1775b2.f21546j = false;
                }
            } else {
                c1775b2.getClass();
            }
            h6.recycle();
            int depth2 = xmlResourceParser.getDepth() + 1;
            while (true) {
                int next2 = xmlResourceParser.next();
                if (next2 == i6 || ((depth = xmlResourceParser.getDepth()) < depth2 && next2 == i8)) {
                    break;
                }
                if (next2 == i7 && depth <= depth2) {
                    if (xmlResourceParser.getName().equals("item")) {
                        TypedArray h7 = G.b.h(resources2, theme, attributeSet, AbstractC1819c.f21823b);
                        int resourceId = h7.getResourceId(z5 ? 1 : 0, z5 ? 1 : 0);
                        int resourceId2 = h7.getResourceId(i6, -1);
                        if (resourceId2 > 0) {
                            drawable2 = C1935q0.d().g(context2, resourceId2);
                        } else {
                            drawable2 = null;
                        }
                        h7.recycle();
                        int attributeCount = attributeSet.getAttributeCount();
                        int[] iArr = new int[attributeCount];
                        int i11 = 0;
                        for (int i12 = 0; i12 < attributeCount; i12++) {
                            int attributeNameResource = attributeSet.getAttributeNameResource(i12);
                            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                                int i13 = i11 + 1;
                                if (!attributeSet.getAttributeBooleanValue(i12, z5)) {
                                    attributeNameResource = -attributeNameResource;
                                }
                                iArr[i11] = attributeNameResource;
                                i11 = i13;
                            }
                        }
                        int[] trimStateSet = StateSet.trimStateSet(iArr, i11);
                    } else if (xmlResourceParser.getName().equals("transition")) {
                        TypedArray h8 = G.b.h(resources2, theme, attributeSet, AbstractC1819c.f21824c);
                        int resourceId3 = h8.getResourceId(2, -1);
                        int resourceId4 = h8.getResourceId(1, -1);
                        int resourceId5 = h8.getResourceId(z5 ? 1 : 0, -1);
                        if (resourceId5 > 0) {
                            drawable = C1935q0.d().g(context2, resourceId5);
                        } else {
                            drawable = null;
                        }
                        boolean z6 = h8.getBoolean(3, z5);
                        h8.recycle();
                        if (drawable == null) {
                            do {
                                next = xmlResourceParser.next();
                            } while (next == 4);
                            if (next == 2) {
                                if (xmlResourceParser.getName().equals("animated-vector")) {
                                    drawable = new C0.e(context2);
                                    drawable.inflate(resources2, xmlResourceParser, attributeSet, theme);
                                } else {
                                    drawable = AbstractC1818b.a(resources, xmlResourceParser, attributeSet, theme);
                                }
                            } else {
                                throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                            }
                        }
                        if (drawable != null) {
                            if (resourceId3 == -1 || resourceId4 == -1) {
                                break;
                            }
                            C1775b c1775b3 = c1778e.f21574z;
                            int a6 = c1775b3.a(drawable);
                            long j7 = resourceId3;
                            long j8 = resourceId4;
                            long j9 = (j7 << 32) | j8;
                            if (z6) {
                                j6 = 8589934592L;
                            } else {
                                j6 = 0;
                            }
                            long j10 = a6;
                            c1775b3.f21537I.a(j9, Long.valueOf(j10 | j6));
                            if (z6) {
                                c1775b3.f21537I.a((j8 << 32) | j7, Long.valueOf(j10 | 4294967296L | j6));
                            }
                            context2 = context;
                            resources2 = resources;
                            i6 = 1;
                            z5 = false;
                            i7 = 2;
                            i8 = 3;
                        } else {
                            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                        }
                    } else {
                        context2 = context;
                        resources2 = resources;
                    }
                    i6 = 1;
                    i7 = 2;
                    i8 = 3;
                }
            }
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
        }
        throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    @Override // h.AbstractC1779f, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // h.AbstractC1779f
    public final void d(C1775b c1775b) {
        this.f21576k = c1775b;
        int i6 = this.f21582q;
        if (i6 >= 0) {
            Drawable d6 = c1775b.d(i6);
            this.f21578m = d6;
            if (d6 != null) {
                b(d6);
            }
        }
        this.f21579n = null;
        this.f21572x = c1775b;
        this.f21574z = c1775b;
    }

    public final Drawable f() {
        if (!this.f21573y) {
            super.mutate();
            C1775b c1775b = this.f21572x;
            c1775b.f21537I = c1775b.f21537I.clone();
            c1775b.f21538J = c1775b.f21538J.clone();
            this.f21573y = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // h.AbstractC1779f, android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        e2.e eVar = this.f21568A;
        if (eVar != null) {
            eVar.O();
            this.f21568A = null;
            c(this.f21569B);
            this.f21569B = -1;
            this.f21570C = -1;
        }
    }

    @Override // h.AbstractC1779f, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.f21571D) {
            f();
            C1775b c1775b = this.f21574z;
            c1775b.f21537I = c1775b.f21537I.clone();
            c1775b.f21538J = c1775b.f21538J.clone();
            this.f21571D = true;
        }
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d1, code lost:
    
        if (c(r1) != false) goto L45;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onStateChange(int[] iArr) {
        boolean z5;
        e2.e c1774a;
        C1775b c1775b = this.f21574z;
        int f6 = c1775b.f(iArr);
        if (f6 < 0) {
            f6 = c1775b.f(StateSet.WILD_CARD);
        }
        int i6 = this.f21582q;
        boolean z6 = false;
        if (f6 != i6) {
            e2.e eVar = this.f21568A;
            if (eVar != null) {
                if (f6 != this.f21569B) {
                    if (f6 == this.f21570C && eVar.d()) {
                        eVar.M();
                        this.f21569B = this.f21570C;
                        this.f21570C = f6;
                    } else {
                        i6 = this.f21569B;
                        eVar.O();
                    }
                }
                z6 = true;
            }
            this.f21568A = null;
            this.f21570C = -1;
            this.f21569B = -1;
            C1775b c1775b2 = this.f21574z;
            int e = c1775b2.e(i6);
            int e4 = c1775b2.e(f6);
            if (e4 != 0 && e != 0) {
                long j6 = e4 | (e << 32);
                int longValue = (int) ((Long) c1775b2.f21537I.f(j6)).longValue();
                if (longValue >= 0) {
                    if ((((Long) c1775b2.f21537I.f(j6)).longValue() & 8589934592L) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    c(longValue);
                    Object obj = this.f21578m;
                    if (obj instanceof AnimationDrawable) {
                        if ((((Long) c1775b2.f21537I.f(j6)).longValue() & 4294967296L) != 0) {
                            z6 = true;
                        }
                        c1774a = new C1776c((AnimationDrawable) obj, z6, z5);
                    } else if (obj instanceof C0.e) {
                        c1774a = new C1774a((C0.e) obj, 1);
                    } else if (obj instanceof Animatable) {
                        c1774a = new C1774a((Animatable) obj, 0);
                    }
                    c1774a.N();
                    this.f21568A = c1774a;
                    this.f21570C = i6;
                    this.f21569B = f6;
                    z6 = true;
                }
            }
        }
        Drawable drawable = this.f21578m;
        if (drawable != null) {
            return drawable.setState(iArr) | z6;
        }
        return z6;
    }

    @Override // h.AbstractC1779f, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        e2.e eVar = this.f21568A;
        if (eVar != null && (visible || z6)) {
            if (z5) {
                eVar.N();
                return visible;
            }
            jumpToCurrentState();
        }
        return visible;
    }
}

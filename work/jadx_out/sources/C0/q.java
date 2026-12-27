package C0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import r.C2039e;

/* loaded from: classes.dex */
public final class q extends h {

    /* renamed from: t, reason: collision with root package name */
    public static final PorterDuff.Mode f725t = PorterDuff.Mode.SRC_IN;

    /* renamed from: l, reason: collision with root package name */
    public o f726l;

    /* renamed from: m, reason: collision with root package name */
    public PorterDuffColorFilter f727m;

    /* renamed from: n, reason: collision with root package name */
    public ColorFilter f728n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f729o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f730p;

    /* renamed from: q, reason: collision with root package name */
    public final float[] f731q;

    /* renamed from: r, reason: collision with root package name */
    public final Matrix f732r;

    /* renamed from: s, reason: collision with root package name */
    public final Rect f733s;

    /* JADX WARN: Type inference failed for: r0v5, types: [C0.o, android.graphics.drawable.Drawable$ConstantState] */
    public q() {
        this.f730p = true;
        this.f731q = new float[9];
        this.f732r = new Matrix();
        this.f733s = new Rect();
        ?? constantState = new Drawable.ConstantState();
        constantState.f716c = null;
        constantState.f717d = f725t;
        constantState.f715b = new n();
        this.f726l = constantState;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.canApplyTheme();
            return false;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f733s;
        copyBounds(rect);
        if (rect.width() > 0 && rect.height() > 0) {
            ColorFilter colorFilter = this.f728n;
            if (colorFilter == null) {
                colorFilter = this.f727m;
            }
            Matrix matrix = this.f732r;
            canvas.getMatrix(matrix);
            float[] fArr = this.f731q;
            matrix.getValues(fArr);
            float abs = Math.abs(fArr[0]);
            float abs2 = Math.abs(fArr[4]);
            float abs3 = Math.abs(fArr[1]);
            float abs4 = Math.abs(fArr[3]);
            if (abs3 != 0.0f || abs4 != 0.0f) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int width = (int) (rect.width() * abs);
            int min = Math.min(2048, width);
            int min2 = Math.min(2048, (int) (rect.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas.translate(rect.left, rect.top);
                if (isAutoMirrored() && android.support.v4.media.session.i.p(this) == 1) {
                    canvas.translate(rect.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                rect.offsetTo(0, 0);
                o oVar = this.f726l;
                Bitmap bitmap = oVar.f718f;
                if (bitmap == null || min != bitmap.getWidth() || min2 != oVar.f718f.getHeight()) {
                    oVar.f718f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    oVar.f722k = true;
                }
                if (!this.f730p) {
                    o oVar2 = this.f726l;
                    oVar2.f718f.eraseColor(0);
                    Canvas canvas2 = new Canvas(oVar2.f718f);
                    n nVar = oVar2.f715b;
                    nVar.a(nVar.g, n.f700p, canvas2, min, min2);
                } else {
                    o oVar3 = this.f726l;
                    if (oVar3.f722k || oVar3.g != oVar3.f716c || oVar3.f719h != oVar3.f717d || oVar3.f721j != oVar3.e || oVar3.f720i != oVar3.f715b.getRootAlpha()) {
                        o oVar4 = this.f726l;
                        oVar4.f718f.eraseColor(0);
                        Canvas canvas3 = new Canvas(oVar4.f718f);
                        n nVar2 = oVar4.f715b;
                        nVar2.a(nVar2.g, n.f700p, canvas3, min, min2);
                        o oVar5 = this.f726l;
                        oVar5.g = oVar5.f716c;
                        oVar5.f719h = oVar5.f717d;
                        oVar5.f720i = oVar5.f715b.getRootAlpha();
                        oVar5.f721j = oVar5.e;
                        oVar5.f722k = false;
                    }
                }
                o oVar6 = this.f726l;
                if (oVar6.f715b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (oVar6.f723l == null) {
                        Paint paint2 = new Paint();
                        oVar6.f723l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    oVar6.f723l.setAlpha(oVar6.f715b.getRootAlpha());
                    oVar6.f723l.setColorFilter(colorFilter);
                    paint = oVar6.f723l;
                }
                canvas.drawBitmap(oVar6.f718f, (Rect) null, rect, paint);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.getAlpha();
        }
        return this.f726l.f715b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f726l.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.getColorFilter();
        }
        return this.f728n;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f678k != null && Build.VERSION.SDK_INT >= 24) {
            return new p(this.f678k.getConstantState());
        }
        this.f726l.f714a = getChangingConfigurations();
        return this.f726l;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.f726l.f715b.f707i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.f726l.f715b.f706h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.isAutoMirrored();
        }
        return this.f726l.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            o oVar = this.f726l;
            if (oVar != null) {
                n nVar = oVar.f715b;
                if (nVar.f712n == null) {
                    nVar.f712n = Boolean.valueOf(nVar.g.a());
                }
                if (!nVar.f712n.booleanValue()) {
                    ColorStateList colorStateList = this.f726l.f716c;
                    if (colorStateList == null || !colorStateList.isStateful()) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [C0.o, android.graphics.drawable.Drawable$ConstantState] */
    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f729o && super.mutate() == this) {
            o oVar = this.f726l;
            ?? constantState = new Drawable.ConstantState();
            constantState.f716c = null;
            constantState.f717d = f725t;
            if (oVar != null) {
                constantState.f714a = oVar.f714a;
                n nVar = new n(oVar.f715b);
                constantState.f715b = nVar;
                if (oVar.f715b.e != null) {
                    nVar.e = new Paint(oVar.f715b.e);
                }
                if (oVar.f715b.f704d != null) {
                    constantState.f715b.f704d = new Paint(oVar.f715b.f704d);
                }
                constantState.f716c = oVar.f716c;
                constantState.f717d = oVar.f717d;
                constantState.e = oVar.e;
            }
            this.f726l = constantState;
            this.f729o = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z5;
        PorterDuff.Mode mode;
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        o oVar = this.f726l;
        ColorStateList colorStateList = oVar.f716c;
        if (colorStateList != null && (mode = oVar.f717d) != null) {
            this.f727m = a(colorStateList, mode);
            invalidateSelf();
            z5 = true;
        } else {
            z5 = false;
        }
        n nVar = oVar.f715b;
        if (nVar.f712n == null) {
            nVar.f712n = Boolean.valueOf(nVar.g.a());
        }
        if (nVar.f712n.booleanValue()) {
            boolean b2 = oVar.f715b.g.b(iArr);
            oVar.f722k |= b2;
            if (b2) {
                invalidateSelf();
                return true;
            }
        }
        return z5;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j6) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j6);
        } else {
            super.scheduleSelf(runnable, j6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.setAlpha(i6);
        } else if (this.f726l.f715b.getRootAlpha() != i6) {
            this.f726l.f715b.setRootAlpha(i6);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z5) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.setAutoMirrored(z5);
        } else {
            this.f726l.e = z5;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f728n = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i6) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            android.support.v4.media.session.i.K(drawable, i6);
        } else {
            setTintList(ColorStateList.valueOf(i6));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        o oVar = this.f726l;
        if (oVar.f716c != colorStateList) {
            oVar.f716c = colorStateList;
            this.f727m = a(colorStateList, oVar.f717d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        o oVar = this.f726l;
        if (oVar.f717d != mode) {
            oVar.f717d = mode;
            this.f727m = a(oVar.f716c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.setVisible(z5, z6);
        }
        return super.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v51, types: [C0.m, C0.j, java.lang.Object] */
    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        n nVar;
        int i6;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        o oVar = this.f726l;
        oVar.f715b = new n();
        TypedArray h6 = G.b.h(resources, theme, attributeSet, a.f655a);
        o oVar2 = this.f726l;
        n nVar2 = oVar2.f715b;
        int i7 = !G.b.e(xmlPullParser, "tintMode") ? -1 : h6.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i7 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i7 != 5) {
            if (i7 != 9) {
                switch (i7) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        oVar2.f717d = mode;
        ColorStateList colorStateList = null;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            h6.getValue(1, typedValue);
            int i8 = typedValue.type;
            if (i8 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i8 >= 28 && i8 <= 31) {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = h6.getResources();
                int resourceId = h6.getResourceId(1, 0);
                ThreadLocal threadLocal = G.c.f1216a;
                try {
                    colorStateList = G.c.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception unused) {
                }
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            oVar2.f716c = colorStateList2;
        }
        boolean z5 = oVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z5 = h6.getBoolean(5, z5);
        }
        oVar2.e = z5;
        float f6 = nVar2.f708j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f6 = h6.getFloat(7, f6);
        }
        nVar2.f708j = f6;
        float f7 = nVar2.f709k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f7 = h6.getFloat(8, f7);
        }
        nVar2.f709k = f7;
        if (nVar2.f708j <= 0.0f) {
            throw new XmlPullParserException(h6.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f7 > 0.0f) {
            nVar2.f706h = h6.getDimension(3, nVar2.f706h);
            float dimension = h6.getDimension(2, nVar2.f707i);
            nVar2.f707i = dimension;
            if (nVar2.f706h <= 0.0f) {
                throw new XmlPullParserException(h6.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = nVar2.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = h6.getFloat(4, alpha);
                }
                nVar2.setAlpha(alpha);
                String string = h6.getString(0);
                if (string != null) {
                    nVar2.f711m = string;
                    nVar2.f713o.put(string, nVar2);
                }
                h6.recycle();
                oVar.f714a = getChangingConfigurations();
                oVar.f722k = true;
                o oVar3 = this.f726l;
                n nVar3 = oVar3.f715b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(nVar3.g);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z6 = true;
                for (int i9 = 1; eventType != i9 && (xmlPullParser.getDepth() >= depth || eventType != 3); i9 = 1) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        k kVar = (k) arrayDeque.peek();
                        if (kVar != null) {
                            boolean equals = "path".equals(name);
                            C2039e c2039e = nVar3.f713o;
                            ArrayList arrayList = kVar.f689b;
                            nVar = nVar3;
                            if (equals) {
                                ?? mVar = new m();
                                mVar.e = 0.0f;
                                mVar.g = 1.0f;
                                mVar.f681h = 1.0f;
                                i6 = depth;
                                mVar.f682i = 0.0f;
                                mVar.f683j = 1.0f;
                                mVar.f684k = 0.0f;
                                Paint.Cap cap2 = Paint.Cap.BUTT;
                                mVar.f685l = cap2;
                                Paint.Join join2 = Paint.Join.MITER;
                                mVar.f686m = join2;
                                mVar.f687n = 4.0f;
                                TypedArray h7 = G.b.h(resources, theme, attributeSet, a.f657c);
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    String string2 = h7.getString(0);
                                    if (string2 != null) {
                                        mVar.f698b = string2;
                                    }
                                    String string3 = h7.getString(2);
                                    if (string3 != null) {
                                        mVar.f697a = com.bumptech.glide.d.l(string3);
                                    }
                                    mVar.f680f = G.b.c(h7, xmlPullParser, theme, "fillColor", 1);
                                    float f8 = mVar.f681h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                        f8 = h7.getFloat(12, f8);
                                    }
                                    mVar.f681h = f8;
                                    int i10 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? h7.getInt(8, -1) : -1;
                                    Paint.Cap cap3 = mVar.f685l;
                                    if (i10 == 0) {
                                        cap = cap2;
                                    } else if (i10 != 1) {
                                        cap = i10 != 2 ? cap3 : Paint.Cap.SQUARE;
                                    } else {
                                        cap = Paint.Cap.ROUND;
                                    }
                                    mVar.f685l = cap;
                                    int i11 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? h7.getInt(9, -1) : -1;
                                    Paint.Join join3 = mVar.f686m;
                                    if (i11 == 0) {
                                        join = join2;
                                    } else if (i11 != 1) {
                                        join = i11 != 2 ? join3 : Paint.Join.BEVEL;
                                    } else {
                                        join = Paint.Join.ROUND;
                                    }
                                    mVar.f686m = join;
                                    float f9 = mVar.f687n;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                        f9 = h7.getFloat(10, f9);
                                    }
                                    mVar.f687n = f9;
                                    mVar.f679d = G.b.c(h7, xmlPullParser, theme, "strokeColor", 3);
                                    float f10 = mVar.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                        f10 = h7.getFloat(11, f10);
                                    }
                                    mVar.g = f10;
                                    float f11 = mVar.e;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                        f11 = h7.getFloat(4, f11);
                                    }
                                    mVar.e = f11;
                                    float f12 = mVar.f683j;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                        f12 = h7.getFloat(6, f12);
                                    }
                                    mVar.f683j = f12;
                                    float f13 = mVar.f684k;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                        f13 = h7.getFloat(7, f13);
                                    }
                                    mVar.f684k = f13;
                                    float f14 = mVar.f682i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                        f14 = h7.getFloat(5, f14);
                                    }
                                    mVar.f682i = f14;
                                    int i12 = mVar.f699c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                        i12 = h7.getInt(13, i12);
                                    }
                                    mVar.f699c = i12;
                                }
                                h7.recycle();
                                arrayList.add(mVar);
                                if (mVar.getPathName() != null) {
                                    c2039e.put(mVar.getPathName(), mVar);
                                }
                                oVar3.f714a = oVar3.f714a;
                                z6 = false;
                            } else {
                                i6 = depth;
                                if ("clip-path".equals(name)) {
                                    m mVar2 = new m();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray h8 = G.b.h(resources, theme, attributeSet, a.f658d);
                                        String string4 = h8.getString(0);
                                        if (string4 != null) {
                                            mVar2.f698b = string4;
                                        }
                                        String string5 = h8.getString(1);
                                        if (string5 != null) {
                                            mVar2.f697a = com.bumptech.glide.d.l(string5);
                                        }
                                        mVar2.f699c = !G.b.e(xmlPullParser, "fillType") ? 0 : h8.getInt(2, 0);
                                        h8.recycle();
                                    }
                                    arrayList.add(mVar2);
                                    if (mVar2.getPathName() != null) {
                                        c2039e.put(mVar2.getPathName(), mVar2);
                                    }
                                    oVar3.f714a = oVar3.f714a;
                                } else if ("group".equals(name)) {
                                    k kVar2 = new k();
                                    TypedArray h9 = G.b.h(resources, theme, attributeSet, a.f656b);
                                    float f15 = kVar2.f690c;
                                    if (G.b.e(xmlPullParser, "rotation")) {
                                        f15 = h9.getFloat(5, f15);
                                    }
                                    kVar2.f690c = f15;
                                    kVar2.f691d = h9.getFloat(1, kVar2.f691d);
                                    kVar2.e = h9.getFloat(2, kVar2.e);
                                    float f16 = kVar2.f692f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                        f16 = h9.getFloat(3, f16);
                                    }
                                    kVar2.f692f = f16;
                                    float f17 = kVar2.g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                        f17 = h9.getFloat(4, f17);
                                    }
                                    kVar2.g = f17;
                                    float f18 = kVar2.f693h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                        f18 = h9.getFloat(6, f18);
                                    }
                                    kVar2.f693h = f18;
                                    float f19 = kVar2.f694i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                        f19 = h9.getFloat(7, f19);
                                    }
                                    kVar2.f694i = f19;
                                    String string6 = h9.getString(0);
                                    if (string6 != null) {
                                        kVar2.f696k = string6;
                                    }
                                    kVar2.c();
                                    h9.recycle();
                                    arrayList.add(kVar2);
                                    arrayDeque.push(kVar2);
                                    if (kVar2.getGroupName() != null) {
                                        c2039e.put(kVar2.getGroupName(), kVar2);
                                    }
                                    oVar3.f714a = oVar3.f714a;
                                }
                            }
                        } else {
                            nVar = nVar3;
                            i6 = depth;
                        }
                    } else {
                        nVar = nVar3;
                        i6 = depth;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    nVar3 = nVar;
                    depth = i6;
                }
                if (!z6) {
                    this.f727m = a(oVar.f716c, oVar.f717d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(h6.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(h6.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public q(o oVar) {
        this.f730p = true;
        this.f731q = new float[9];
        this.f732r = new Matrix();
        this.f733s = new Rect();
        this.f726l = oVar;
        this.f727m = a(oVar.f716c, oVar.f717d);
    }
}

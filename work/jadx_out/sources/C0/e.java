package C0;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import r.C2044j;

/* loaded from: classes.dex */
public final class e extends h implements Animatable {

    /* renamed from: m, reason: collision with root package name */
    public final Context f673m;

    /* renamed from: n, reason: collision with root package name */
    public final b f674n = new b(this);

    /* renamed from: l, reason: collision with root package name */
    public final c f672l = new Drawable.ConstantState();

    /* JADX WARN: Type inference failed for: r2v1, types: [android.graphics.drawable.Drawable$ConstantState, C0.c] */
    public e(Context context) {
        this.f673m = context;
    }

    @Override // C0.h, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        c cVar = this.f672l;
        cVar.f666a.draw(canvas);
        if (cVar.f667b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.getAlpha();
        }
        return this.f672l.f666a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f672l.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.getColorFilter();
        }
        return this.f672l.f666a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f678k != null && Build.VERSION.SDK_INT >= 24) {
            return new d(0, this.f678k.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return this.f672l.f666a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return this.f672l.f666a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return this.f672l.f666a.getOpacity();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0164, code lost:
    
        if (r8.f667b != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0166, code lost:
    
        r8.f667b = new android.animation.AnimatorSet();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x016d, code lost:
    
        r8.f667b.playTogether(r8.f668c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0174, code lost:
    
        return;
     */
    /* JADX WARN: Type inference failed for: r12v9, types: [r.e, r.j] */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        XmlResourceParser animation;
        Animator a6;
        q qVar;
        int next;
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            c cVar = this.f672l;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                XmlResourceParser xmlResourceParser = null;
                if ("animated-vector".equals(name)) {
                    TypedArray h6 = G.b.h(resources, theme, attributeSet, a.e);
                    int resourceId = h6.getResourceId(0, 0);
                    if (resourceId != 0) {
                        PorterDuff.Mode mode = q.f725t;
                        if (Build.VERSION.SDK_INT >= 24) {
                            qVar = new q();
                            ThreadLocal threadLocal = G.n.f1239a;
                            qVar.f678k = resources.getDrawable(resourceId, theme);
                        } else {
                            try {
                                XmlResourceParser xml = resources.getXml(resourceId);
                                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                                do {
                                    next = xml.next();
                                    if (next == 2) {
                                        break;
                                    }
                                } while (next != 1);
                                if (next == 2) {
                                    qVar = new q();
                                    qVar.inflate(resources, xml, asAttributeSet, theme);
                                } else {
                                    throw new XmlPullParserException("No start tag found");
                                    break;
                                }
                            } catch (IOException | XmlPullParserException unused) {
                                qVar = null;
                            }
                        }
                        qVar.f730p = false;
                        qVar.setCallback(this.f674n);
                        q qVar2 = cVar.f666a;
                        if (qVar2 != null) {
                            qVar2.setCallback(null);
                        }
                        cVar.f666a = qVar;
                    }
                    h6.recycle();
                } else if ("target".equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, a.f659f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f673m;
                        if (context != null) {
                            if (Build.VERSION.SDK_INT >= 24) {
                                a6 = AnimatorInflater.loadAnimator(context, resourceId2);
                            } else {
                                Resources resources2 = context.getResources();
                                Resources.Theme theme2 = context.getTheme();
                                try {
                                    try {
                                        animation = resources2.getAnimation(resourceId2);
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                } catch (IOException e) {
                                    e = e;
                                } catch (XmlPullParserException e4) {
                                    e = e4;
                                }
                                try {
                                    a6 = a.a(context, resources2, theme2, animation, Xml.asAttributeSet(animation), null, 0);
                                    animation.close();
                                } catch (IOException e6) {
                                    e = e6;
                                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                    notFoundException.initCause(e);
                                    throw notFoundException;
                                } catch (XmlPullParserException e7) {
                                    e = e7;
                                    Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                    notFoundException2.initCause(e);
                                    throw notFoundException2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    xmlResourceParser = animation;
                                    if (xmlResourceParser != null) {
                                        xmlResourceParser.close();
                                    }
                                    throw th;
                                }
                            }
                            a6.setTarget(cVar.f666a.f726l.f715b.f713o.get(string));
                            if (cVar.f668c == null) {
                                cVar.f668c = new ArrayList();
                                cVar.f669d = new C2044j(0);
                            }
                            cVar.f668c.add(a6);
                            cVar.f669d.put(a6, string);
                        } else {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.isAutoMirrored();
        }
        return this.f672l.f666a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return ((AnimatedVectorDrawable) drawable).isRunning();
        }
        return this.f672l.f667b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return this.f672l.f666a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f672l.f666a.setBounds(rect);
        }
    }

    @Override // C0.h, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i6) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.setLevel(i6);
        }
        return this.f672l.f666a.setLevel(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        return this.f672l.f666a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.setAlpha(i6);
        } else {
            this.f672l.f666a.setAlpha(i6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z5) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.setAutoMirrored(z5);
        } else {
            this.f672l.f666a.setAutoMirrored(z5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f672l.f666a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i6) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            android.support.v4.media.session.i.K(drawable, i6);
        } else {
            this.f672l.f666a.setTint(i6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.f672l.f666a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.f672l.f666a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            return drawable.setVisible(z5, z6);
        }
        this.f672l.f666a.setVisible(z5, z6);
        return super.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        c cVar = this.f672l;
        if (cVar.f667b.isStarted()) {
            return;
        }
        cVar.f667b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f678k;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f672l.f667b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}

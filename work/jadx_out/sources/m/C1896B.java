package m;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import f.AbstractC1735a;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: m.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1896B {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f22336d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22337a = 2;

    /* renamed from: b, reason: collision with root package name */
    public View f22338b;

    /* renamed from: c, reason: collision with root package name */
    public Object f22339c;

    public /* synthetic */ C1896B() {
    }

    public KeyListener a(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            ((m2.h) ((f5.h) this.f22339c).f21401l).getClass();
            if (keyListener instanceof Z.e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return new Z.e(keyListener);
        }
        return keyListener;
    }

    public void b(AttributeSet attributeSet, int i6) {
        switch (this.f22337a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f22338b;
                g2.e E5 = g2.e.E(absSeekBar.getContext(), attributeSet, f22336d, i6);
                Drawable u4 = E5.u(0);
                if (u4 != null) {
                    if (u4 instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) u4;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i7 = 0; i7 < numberOfFrames; i7++) {
                            Drawable e = e(animationDrawable.getFrame(i7), true);
                            e.setLevel(10000);
                            animationDrawable2.addFrame(e, animationDrawable.getDuration(i7));
                        }
                        animationDrawable2.setLevel(10000);
                        u4 = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(u4);
                }
                Drawable u5 = E5.u(1);
                if (u5 != null) {
                    absSeekBar.setProgressDrawable(e(u5, false));
                }
                E5.G();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.f22338b).getContext().obtainStyledAttributes(attributeSet, AbstractC1735a.f21335j, i6, 0);
                try {
                    boolean z5 = true;
                    if (obtainStyledAttributes.hasValue(14)) {
                        z5 = obtainStyledAttributes.getBoolean(14, true);
                    }
                    obtainStyledAttributes.recycle();
                    d(z5);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public Z.b c(InputConnection inputConnection, EditorInfo editorInfo) {
        f5.h hVar = (f5.h) this.f22339c;
        if (inputConnection == null) {
            hVar.getClass();
            inputConnection = null;
        } else {
            m2.h hVar2 = (m2.h) hVar.f21401l;
            hVar2.getClass();
            if (!(inputConnection instanceof Z.b)) {
                inputConnection = new Z.b((EditText) hVar2.f22687l, inputConnection, editorInfo);
            }
        }
        return (Z.b) inputConnection;
    }

    public void d(boolean z5) {
        Z.i iVar = (Z.i) ((m2.h) ((f5.h) this.f22339c).f21401l).f22688m;
        if (iVar.f4165m != z5) {
            if (iVar.f4164l != null) {
                androidx.emoji2.text.h a6 = androidx.emoji2.text.h.a();
                Z.h hVar = iVar.f4164l;
                a6.getClass();
                com.bumptech.glide.d.j(hVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a6.f5960a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a6.f5961b.remove(hVar);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            iVar.f4165m = z5;
            if (z5) {
                Z.i.a(iVar.f4163k, androidx.emoji2.text.h.a().b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable e(Drawable drawable, boolean z5) {
        boolean z6;
        if (drawable instanceof I.c) {
            I.d dVar = (I.d) ((I.c) drawable);
            Drawable drawable2 = dVar.f1521p;
            if (drawable2 != null) {
                dVar.g(e(drawable2, z5));
                return drawable;
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i6 = 0; i6 < numberOfLayers; i6++) {
                    int id = layerDrawable.getId(i6);
                    Drawable drawable3 = layerDrawable.getDrawable(i6);
                    if (id != 16908301 && id != 16908303) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    drawableArr[i6] = e(drawable3, z6);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i7 = 0; i7 < numberOfLayers; i7++) {
                    layerDrawable2.setId(i7, layerDrawable.getId(i7));
                    if (Build.VERSION.SDK_INT >= 23) {
                        D.c.x(layerDrawable, layerDrawable2, i7);
                    }
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.f22339c) == null) {
                    this.f22339c = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                if (z5) {
                    return new ClipDrawable(shapeDrawable, 3, 1);
                }
                return shapeDrawable;
            }
        }
        return drawable;
    }

    public C1896B(AbsSeekBar absSeekBar) {
        this.f22338b = absSeekBar;
    }

    public C1896B(EditText editText) {
        this.f22338b = editText;
        this.f22339c = new f5.h(editText);
    }
}

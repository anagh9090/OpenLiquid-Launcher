package androidx.core.graphics.drawable;

import D.c;
import D.x;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f5893k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    public int f5894a;

    /* renamed from: b, reason: collision with root package name */
    public Object f5895b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f5896c;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f5897d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f5898f;
    public ColorStateList g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f5899h;

    /* renamed from: i, reason: collision with root package name */
    public String f5900i;

    /* renamed from: j, reason: collision with root package name */
    public String f5901j;

    public IconCompat() {
        this.f5894a = -1;
        this.f5896c = null;
        this.f5897d = null;
        this.e = 0;
        this.f5898f = 0;
        this.g = null;
        this.f5899h = f5893k;
        this.f5900i = null;
    }

    public static Bitmap a(Bitmap bitmap, boolean z5) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f6 = min;
        float f7 = 0.5f * f6;
        float f8 = 0.9166667f * f7;
        if (z5) {
            float f9 = 0.010416667f * f6;
            paint.setColor(0);
            paint.setShadowLayer(f9, 0.0f, f6 * 0.020833334f, 1023410176);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.setShadowLayer(f9, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f7, f7, f8, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    public static IconCompat b(int i6) {
        if (i6 != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.e = i6;
            iconCompat.f5895b = "";
            iconCompat.f5901j = "";
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    public final Bitmap c() {
        int i6 = this.f5894a;
        if (i6 == -1 && Build.VERSION.SDK_INT >= 23) {
            Object obj = this.f5895b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i6 == 1) {
            return (Bitmap) this.f5895b;
        }
        if (i6 == 5) {
            return a((Bitmap) this.f5895b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public final int d() {
        int i6;
        int i7 = this.f5894a;
        if (i7 == -1 && (i6 = Build.VERSION.SDK_INT) >= 23) {
            Object obj = this.f5895b;
            if (i6 >= 28) {
                return x.d(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return 0;
            }
        }
        if (i7 == 2) {
            return this.e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public final int e() {
        int i6;
        int i7 = this.f5894a;
        if (i7 == -1 && (i6 = Build.VERSION.SDK_INT) >= 23) {
            Object obj = this.f5895b;
            if (i6 >= 28) {
                return x.l(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException unused) {
                Objects.toString(obj);
                return -1;
            } catch (NoSuchMethodException unused2) {
                Objects.toString(obj);
                return -1;
            } catch (InvocationTargetException unused3) {
                Objects.toString(obj);
                return -1;
            }
        }
        return i7;
    }

    public final Uri f() {
        int i6;
        int i7 = this.f5894a;
        if (i7 == -1 && (i6 = Build.VERSION.SDK_INT) >= 23) {
            Object obj = this.f5895b;
            if (i6 >= 28) {
                return x.m(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
        if (i7 != 4 && i7 != 6) {
            throw new IllegalStateException("called getUri() on " + this);
        }
        return Uri.parse((String) this.f5895b);
    }

    public final Icon g(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return c.w(this, context);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 23+");
    }

    public final String toString() {
        String str;
        if (this.f5894a == -1) {
            return String.valueOf(this.f5895b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f5894a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f5894a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f5895b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f5895b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f5901j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(d())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.e);
                if (this.f5898f != 0) {
                    sb.append(" off=");
                    sb.append(this.f5898f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f5895b);
                break;
        }
        if (this.g != null) {
            sb.append(" tint=");
            sb.append(this.g);
        }
        if (this.f5899h != f5893k) {
            sb.append(" mode=");
            sb.append(this.f5899h);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i6) {
        this.f5896c = null;
        this.f5897d = null;
        this.e = 0;
        this.f5898f = 0;
        this.g = null;
        this.f5899h = f5893k;
        this.f5900i = null;
        this.f5894a = i6;
    }
}

package p1;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f23425k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final WeakReference f23426l;

    public c(d dVar) {
        this.f23426l = new WeakReference(dVar);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i6;
        int i7;
        int i8;
        int i9;
        switch (this.f23425k) {
            case 0:
                Log.isLoggable("CustomViewTarget", 2);
                d dVar = (d) this.f23426l.get();
                if (dVar != null) {
                    ArrayList arrayList = dVar.f23429b;
                    if (!arrayList.isEmpty()) {
                        View view = dVar.f23428a;
                        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        int i10 = 0;
                        if (layoutParams != null) {
                            i6 = layoutParams.width;
                        } else {
                            i6 = 0;
                        }
                        int a6 = dVar.a(view.getWidth(), i6, paddingRight);
                        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        if (layoutParams2 != null) {
                            i7 = layoutParams2.height;
                        } else {
                            i7 = 0;
                        }
                        int a7 = dVar.a(view.getHeight(), i7, paddingBottom);
                        if (a6 > 0 || a6 == Integer.MIN_VALUE) {
                            if (a7 > 0 || a7 == Integer.MIN_VALUE) {
                                ArrayList arrayList2 = new ArrayList(arrayList);
                                int size = arrayList2.size();
                                while (i10 < size) {
                                    Object obj = arrayList2.get(i10);
                                    i10++;
                                    ((o1.f) ((e) obj)).l(a6, a7);
                                }
                                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                                if (viewTreeObserver.isAlive()) {
                                    viewTreeObserver.removeOnPreDrawListener(dVar.f23430c);
                                }
                                dVar.f23430c = null;
                                arrayList.clear();
                                return true;
                            }
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            default:
                Log.isLoggable("ViewTarget", 2);
                g gVar = (g) this.f23426l.get();
                if (gVar != null) {
                    ArrayList arrayList3 = gVar.f23433b;
                    if (!arrayList3.isEmpty()) {
                        ImageView imageView = gVar.f23432a;
                        int paddingRight2 = imageView.getPaddingRight() + imageView.getPaddingLeft();
                        ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                        int i11 = 0;
                        if (layoutParams3 != null) {
                            i8 = layoutParams3.width;
                        } else {
                            i8 = 0;
                        }
                        int a8 = gVar.a(imageView.getWidth(), i8, paddingRight2);
                        int paddingBottom2 = imageView.getPaddingBottom() + imageView.getPaddingTop();
                        ViewGroup.LayoutParams layoutParams4 = imageView.getLayoutParams();
                        if (layoutParams4 != null) {
                            i9 = layoutParams4.height;
                        } else {
                            i9 = 0;
                        }
                        int a9 = gVar.a(imageView.getHeight(), i9, paddingBottom2);
                        if (a8 > 0 || a8 == Integer.MIN_VALUE) {
                            if (a9 > 0 || a9 == Integer.MIN_VALUE) {
                                ArrayList arrayList4 = new ArrayList(arrayList3);
                                int size2 = arrayList4.size();
                                while (i11 < size2) {
                                    Object obj2 = arrayList4.get(i11);
                                    i11++;
                                    ((o1.f) ((e) obj2)).l(a8, a9);
                                }
                                ViewTreeObserver viewTreeObserver2 = imageView.getViewTreeObserver();
                                if (viewTreeObserver2.isAlive()) {
                                    viewTreeObserver2.removeOnPreDrawListener(gVar.f23434c);
                                }
                                gVar.f23434c = null;
                                arrayList3.clear();
                                return true;
                            }
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
        }
    }

    public c(g gVar) {
        this.f23426l = new WeakReference(gVar);
    }
}

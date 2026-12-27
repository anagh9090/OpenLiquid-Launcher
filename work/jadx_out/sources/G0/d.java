package G0;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Array;
import java.util.Arrays;
import r0.AbstractC2062Q;
import r0.C2058M;

/* loaded from: classes.dex */
public final class d extends AbstractC2062Q {

    /* renamed from: a, reason: collision with root package name */
    public f f1257a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewPager2 f1258b;

    /* renamed from: c, reason: collision with root package name */
    public final l f1259c;

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayoutManager f1260d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f1261f;
    public final c g;

    /* renamed from: h, reason: collision with root package name */
    public int f1262h;

    /* renamed from: i, reason: collision with root package name */
    public int f1263i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f1264j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f1265k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f1266l;

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, G0.c] */
    public d(ViewPager2 viewPager2) {
        this.f1258b = viewPager2;
        l lVar = viewPager2.f6570s;
        this.f1259c = lVar;
        this.f1260d = (LinearLayoutManager) lVar.getLayoutManager();
        this.g = new Object();
        d();
    }

    @Override // r0.AbstractC2062Q
    public final void a(RecyclerView recyclerView, int i6) {
        boolean z5;
        f fVar;
        f fVar2;
        int i7 = this.e;
        boolean z6 = true;
        if ((i7 != 1 || this.f1261f != 1) && i6 == 1) {
            this.e = 1;
            int i8 = this.f1263i;
            if (i8 != -1) {
                this.f1262h = i8;
                this.f1263i = -1;
            } else if (this.f1262h == -1) {
                this.f1262h = this.f1260d.N0();
            }
            c(1);
            return;
        }
        if (i7 != 1 && i7 != 4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5 && i6 == 2) {
            if (this.f1265k) {
                c(2);
                this.f1264j = true;
                return;
            }
            return;
        }
        if (i7 != 1 && i7 != 4) {
            z6 = false;
        }
        c cVar = this.g;
        if (z6 && i6 == 0) {
            e();
            if (!this.f1265k) {
                int i9 = cVar.f1255b;
                if (i9 != -1 && (fVar2 = this.f1257a) != null) {
                    fVar2.b(i9, 0.0f, 0);
                }
            } else if (cVar.f1256c == 0) {
                int i10 = this.f1262h;
                int i11 = cVar.f1255b;
                if (i10 != i11 && (fVar = this.f1257a) != null) {
                    fVar.c(i11);
                }
            }
            c(0);
            d();
        }
        if (this.e == 2 && i6 == 0 && this.f1266l) {
            e();
            if (cVar.f1256c == 0) {
                int i12 = this.f1263i;
                int i13 = cVar.f1255b;
                if (i12 != i13) {
                    if (i13 == -1) {
                        i13 = 0;
                    }
                    f fVar3 = this.f1257a;
                    if (fVar3 != null) {
                        fVar3.c(i13);
                    }
                }
                c(0);
                d();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r7 == r8) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    @Override // r0.AbstractC2062Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i6, int i7) {
        int i8;
        f fVar;
        boolean z5;
        boolean z6;
        this.f1265k = true;
        e();
        boolean z7 = this.f1264j;
        c cVar = this.g;
        if (z7) {
            this.f1264j = false;
            if (i7 <= 0) {
                if (i7 == 0) {
                    if (i6 < 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (this.f1258b.f6567p.D() == 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                }
                i8 = cVar.f1255b;
                this.f1263i = i8;
                if (this.f1262h != i8 && (fVar = this.f1257a) != null) {
                    fVar.c(i8);
                }
            }
            if (cVar.f1256c != 0) {
                i8 = cVar.f1255b + 1;
                this.f1263i = i8;
                if (this.f1262h != i8) {
                    fVar.c(i8);
                }
            }
            i8 = cVar.f1255b;
            this.f1263i = i8;
            if (this.f1262h != i8) {
            }
        } else if (this.e == 0) {
            int i9 = cVar.f1255b;
            if (i9 == -1) {
                i9 = 0;
            }
            f fVar2 = this.f1257a;
            if (fVar2 != null) {
                fVar2.c(i9);
            }
        }
        int i10 = cVar.f1255b;
        if (i10 == -1) {
            i10 = 0;
        }
        float f6 = cVar.f1254a;
        int i11 = cVar.f1256c;
        f fVar3 = this.f1257a;
        if (fVar3 != null) {
            fVar3.b(i10, f6, i11);
        }
        int i12 = cVar.f1255b;
        int i13 = this.f1263i;
        if ((i12 == i13 || i13 == -1) && cVar.f1256c == 0 && this.f1261f != 1) {
            c(0);
            d();
        }
    }

    public final void c(int i6) {
        if ((this.e != 3 || this.f1261f != 0) && this.f1261f != i6) {
            this.f1261f = i6;
            f fVar = this.f1257a;
            if (fVar != null) {
                fVar.a(i6);
            }
        }
    }

    public final void d() {
        this.e = 0;
        this.f1261f = 0;
        c cVar = this.g;
        cVar.f1255b = -1;
        cVar.f1254a = 0.0f;
        cVar.f1256c = 0;
        this.f1262h = -1;
        this.f1263i = -1;
        this.f1264j = false;
        this.f1265k = false;
        this.f1266l = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0138, code lost:
    
        r1 = r0.v();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x013c, code lost:
    
        if (r3 >= r1) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0146, code lost:
    
        if (G0.a.a(r0.u(r3)) != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0148, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0152, code lost:
    
        throw new java.lang.IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0153, code lost:
    
        r1 = java.util.Locale.US;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0162, code lost:
    
        throw new java.lang.IllegalStateException(com.google.android.gms.internal.ads.Up.j(r2.f1256c, "Page can only be offset by a positive amount, not by "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x012f, code lost:
    
        if (r5[r1 - 1][1] >= r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0136, code lost:
    
        if (r0.v() <= 1) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        int top;
        boolean z5;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int top2;
        int i6;
        int bottom;
        int i7;
        LinearLayoutManager linearLayoutManager = this.f1260d;
        int N02 = linearLayoutManager.N0();
        c cVar = this.g;
        cVar.f1255b = N02;
        int i8 = 0;
        float f6 = 0.0f;
        if (N02 == -1) {
            cVar.f1255b = -1;
            cVar.f1254a = 0.0f;
            cVar.f1256c = 0;
            return;
        }
        View q5 = linearLayoutManager.q(N02);
        if (q5 == null) {
            cVar.f1255b = -1;
            cVar.f1254a = 0.0f;
            cVar.f1256c = 0;
            return;
        }
        int i9 = ((C2058M) q5.getLayoutParams()).f23612b.left;
        int i10 = ((C2058M) q5.getLayoutParams()).f23612b.right;
        int i11 = ((C2058M) q5.getLayoutParams()).f23612b.top;
        int i12 = ((C2058M) q5.getLayoutParams()).f23612b.bottom;
        ViewGroup.LayoutParams layoutParams = q5.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            i9 += marginLayoutParams2.leftMargin;
            i10 += marginLayoutParams2.rightMargin;
            i11 += marginLayoutParams2.topMargin;
            i12 += marginLayoutParams2.bottomMargin;
        }
        int height = q5.getHeight() + i11 + i12;
        int width = q5.getWidth() + i9 + i10;
        int i13 = linearLayoutManager.f6380p;
        l lVar = this.f1259c;
        if (i13 == 0) {
            top = (q5.getLeft() - i9) - lVar.getPaddingLeft();
            if (this.f1258b.f6567p.D() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (q5.getTop() - i11) - lVar.getPaddingTop();
        }
        int i14 = -top;
        cVar.f1256c = i14;
        if (i14 < 0) {
            int v5 = linearLayoutManager.v();
            if (v5 != 0) {
                if (linearLayoutManager.f6380p == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, v5, 2);
                for (int i15 = 0; i15 < v5; i15++) {
                    View u4 = linearLayoutManager.u(i15);
                    if (u4 != null) {
                        ViewGroup.LayoutParams layoutParams2 = u4.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                        } else {
                            marginLayoutParams = a.f1251a;
                        }
                        int[] iArr2 = iArr[i15];
                        if (z5) {
                            top2 = u4.getLeft();
                            i6 = marginLayoutParams.leftMargin;
                        } else {
                            top2 = u4.getTop();
                            i6 = marginLayoutParams.topMargin;
                        }
                        iArr2[0] = top2 - i6;
                        int[] iArr3 = iArr[i15];
                        if (z5) {
                            bottom = u4.getRight();
                            i7 = marginLayoutParams.rightMargin;
                        } else {
                            bottom = u4.getBottom();
                            i7 = marginLayoutParams.bottomMargin;
                        }
                        iArr3[1] = bottom + i7;
                    } else {
                        throw new IllegalStateException("null view contained in the view hierarchy");
                    }
                }
                Arrays.sort(iArr, new B.j(3));
                int i16 = 1;
                while (true) {
                    if (i16 < v5) {
                        if (iArr[i16 - 1][1] != iArr[i16][0]) {
                            break;
                        } else {
                            i16++;
                        }
                    } else {
                        int[] iArr4 = iArr[0];
                        int i17 = iArr4[1];
                        int i18 = iArr4[0];
                        int i19 = i17 - i18;
                        if (i18 <= 0) {
                        }
                    }
                }
            }
        } else {
            if (height != 0) {
                f6 = i14 / height;
            }
            cVar.f1254a = f6;
        }
    }
}

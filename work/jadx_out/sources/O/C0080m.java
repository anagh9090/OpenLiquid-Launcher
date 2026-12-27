package O;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Objects;

/* renamed from: O.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0080m {

    /* renamed from: a, reason: collision with root package name */
    public ViewParent f2276a;

    /* renamed from: b, reason: collision with root package name */
    public ViewParent f2277b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f2278c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2279d;
    public int[] e;

    public C0080m(ViewGroup viewGroup) {
        this.f2278c = viewGroup;
    }

    public final boolean a(float f6, float f7, boolean z5) {
        ViewParent e;
        if (this.f2279d && (e = e(0)) != null) {
            try {
                return e.onNestedFling(this.f2278c, f6, f7, z5);
            } catch (AbstractMethodError unused) {
                Objects.toString(e);
            }
        }
        return false;
    }

    public final boolean b(float f6, float f7) {
        ViewParent e;
        if (this.f2279d && (e = e(0)) != null) {
            try {
                return e.onNestedPreFling(this.f2278c, f6, f7);
            } catch (AbstractMethodError unused) {
                Objects.toString(e);
            }
        }
        return false;
    }

    public final boolean c(int i6, int i7, int i8, int[] iArr, int[] iArr2) {
        ViewParent e;
        int i9;
        int i10;
        int[] iArr3;
        if (!this.f2279d || (e = e(i8)) == null) {
            return false;
        }
        if (i6 == 0 && i7 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f2278c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i9 = iArr2[0];
            i10 = iArr2[1];
        } else {
            i9 = 0;
            i10 = 0;
        }
        if (iArr == null) {
            if (this.e == null) {
                this.e = new int[2];
            }
            iArr3 = this.e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (e instanceof InterfaceC0081n) {
            ((InterfaceC0081n) e).onNestedPreScroll(viewGroup, i6, i7, iArr3, i8);
        } else if (i8 == 0) {
            try {
                e.onNestedPreScroll(viewGroup, i6, i7, iArr3);
            } catch (AbstractMethodError unused) {
                Objects.toString(e);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i9;
            iArr2[1] = iArr2[1] - i10;
        }
        if (iArr3[0] == 0 && iArr3[1] == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        ViewParent e;
        int i11;
        int i12;
        int[] iArr3;
        ViewGroup viewGroup;
        if (this.f2279d && (e = e(i10)) != null) {
            if (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) {
                if (iArr != null) {
                    iArr[0] = 0;
                    iArr[1] = 0;
                    return false;
                }
            } else {
                ViewGroup viewGroup2 = this.f2278c;
                if (iArr != null) {
                    viewGroup2.getLocationInWindow(iArr);
                    i11 = iArr[0];
                    i12 = iArr[1];
                } else {
                    i11 = 0;
                    i12 = 0;
                }
                if (iArr2 == null) {
                    if (this.e == null) {
                        this.e = new int[2];
                    }
                    int[] iArr4 = this.e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (e instanceof InterfaceC0082o) {
                    InterfaceC0082o interfaceC0082o = (InterfaceC0082o) e;
                    viewGroup = viewGroup2;
                    interfaceC0082o.onNestedScroll(viewGroup, i6, i7, i8, i9, i10, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i8;
                    iArr3[1] = iArr3[1] + i9;
                    if (e instanceof InterfaceC0081n) {
                        InterfaceC0081n interfaceC0081n = (InterfaceC0081n) e;
                        viewGroup = viewGroup2;
                        interfaceC0081n.onNestedScroll(viewGroup, i6, i7, i8, i9, i10);
                    } else {
                        if (i10 == 0) {
                            try {
                                e.onNestedScroll(viewGroup2, i6, i7, i8, i9);
                            } catch (AbstractMethodError unused) {
                                Objects.toString(e);
                            }
                        }
                        if (iArr != null) {
                            viewGroup2.getLocationInWindow(iArr);
                            iArr[0] = iArr[0] - i11;
                            iArr[1] = iArr[1] - i12;
                        }
                        return true;
                    }
                }
                viewGroup2 = viewGroup;
                if (iArr != null) {
                }
                return true;
            }
        }
        return false;
    }

    public final ViewParent e(int i6) {
        if (i6 != 0) {
            if (i6 != 1) {
                return null;
            }
            return this.f2277b;
        }
        return this.f2276a;
    }

    public final boolean f(int i6) {
        if (e(i6) != null) {
            return true;
        }
        return false;
    }

    public final boolean g(int i6, int i7) {
        boolean onStartNestedScroll;
        if (!f(i7)) {
            if (this.f2279d) {
                View view = this.f2278c;
                View view2 = view;
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z5 = parent instanceof InterfaceC0081n;
                    if (z5) {
                        onStartNestedScroll = ((InterfaceC0081n) parent).onStartNestedScroll(view2, view, i6, i7);
                    } else {
                        if (i7 == 0) {
                            try {
                                onStartNestedScroll = parent.onStartNestedScroll(view2, view, i6);
                            } catch (AbstractMethodError unused) {
                                Objects.toString(parent);
                            }
                        }
                        onStartNestedScroll = false;
                    }
                    if (onStartNestedScroll) {
                        if (i7 != 0) {
                            if (i7 == 1) {
                                this.f2277b = parent;
                            }
                        } else {
                            this.f2276a = parent;
                        }
                        if (z5) {
                            ((InterfaceC0081n) parent).onNestedScrollAccepted(view2, view, i6, i7);
                        } else if (i7 == 0) {
                            try {
                                parent.onNestedScrollAccepted(view2, view, i6);
                            } catch (AbstractMethodError unused2) {
                                Objects.toString(parent);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view2 = parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void h(int i6) {
        ViewParent e = e(i6);
        if (e != null) {
            boolean z5 = e instanceof InterfaceC0081n;
            ViewGroup viewGroup = this.f2278c;
            if (z5) {
                ((InterfaceC0081n) e).onStopNestedScroll(viewGroup, i6);
            } else if (i6 == 0) {
                try {
                    e.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError unused) {
                    Objects.toString(e);
                }
            }
            if (i6 != 0) {
                if (i6 == 1) {
                    this.f2277b = null;
                    return;
                }
                return;
            }
            this.f2276a = null;
        }
    }
}

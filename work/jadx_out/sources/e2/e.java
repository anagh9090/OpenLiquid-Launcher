package e2;

import O.InterfaceC0079l;
import O.Q;
import O.S;
import O.W;
import X0.k;
import a1.C0156f;
import a1.InterfaceC0151a;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0189f;
import c1.C0227a;
import com.bumptech.glide.j;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.data.m;
import com.bumptech.glide.manager.r;
import com.bumptech.glide.module.AppGlideModule;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.Hotseat;
import com.luutinhit.launcher6.L;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.UninstallDropTarget;
import com.luutinhit.launcher6.V2;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.activity.u;
import d1.C1702B;
import d1.C1708b;
import d1.C1715i;
import d1.z;
import g1.C1748A;
import g1.C1751D;
import g1.C1752a;
import g1.C1753b;
import g1.C1754c;
import g1.C1757f;
import g1.C1758g;
import g1.p;
import g1.w;
import i1.C1822a;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import k0.AbstractC1854a;
import k1.C1856a;
import k1.C1857b;
import k1.C1863h;
import m3.C1956d;
import w3.j0;
import w4.AbstractC2207d;
import w4.AbstractC2212i;
import x0.C2223c;
import x4.C2241a;
import x4.C2243c;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static ClassLoader f21291a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Thread f21292b = null;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f21293c = false;

    /* renamed from: d, reason: collision with root package name */
    public static Method f21294d = null;
    public static boolean e = false;

    /* renamed from: f, reason: collision with root package name */
    public static Field f21295f;
    public static Field g;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f21296h;

    /* JADX WARN: Removed duplicated region for block: B:51:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A(View view, int i6, KeyEvent keyEvent) {
        Launcher launcher;
        Hotseat hotseat;
        int[][] h6;
        int i7;
        int i8;
        View childAt;
        int i9;
        View t5;
        View view2;
        boolean D5 = j0.D(i6);
        if (keyEvent.getAction() != 1 && D5) {
            Context context = view.getContext();
            if (context instanceof Launcher) {
                launcher = (Launcher) context;
            } else {
                launcher = null;
            }
            if (launcher != null) {
                C1555b0 deviceProfile = launcher.getDeviceProfile();
                ViewParent parent = view.getParent();
                if (parent instanceof V2) {
                    V2 v22 = (V2) parent;
                    ViewParent parent2 = v22.getParent();
                    if (parent2 instanceof CellLayout) {
                        CellLayout cellLayout = (CellLayout) parent2;
                        ViewParent parent3 = cellLayout.getParent();
                        if (parent3 instanceof Workspace) {
                            Workspace workspace = (Workspace) parent3;
                            ViewParent parent4 = workspace.getParent();
                            if ((parent4 instanceof ViewGroup) && (hotseat = (Hotseat) ((ViewGroup) parent4).findViewById(R.id.hotseat)) != null && hotseat.getChildCount() != 0) {
                                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) view.getTag();
                                int indexOfChild = v22.indexOfChild(view);
                                int indexOfChild2 = workspace.indexOfChild(cellLayout);
                                int childCount = workspace.getChildCount();
                                View childAt2 = hotseat.getChildAt(0);
                                if (childAt2 instanceof CellLayout) {
                                    CellLayout cellLayout2 = (CellLayout) childAt2;
                                    V2 shortcutsAndWidgets = cellLayout2.getShortcutsAndWidgets();
                                    if (i6 == 20) {
                                        deviceProfile.getClass();
                                        h6 = j0.i(cellLayout, cellLayout2, deviceProfile.f17796a.f18286l);
                                    } else {
                                        if (i6 == 22) {
                                            deviceProfile.getClass();
                                        }
                                        int keyCode = keyEvent.getKeyCode();
                                        if ((keyCode == 67 || keyCode == 112) && keyEvent.hasModifiers(4097)) {
                                            h6 = j0.h(cellLayout);
                                            if (UninstallDropTarget.F(launcher, abstractC1584i1)) {
                                                UninstallDropTarget.D(launcher, abstractC1584i1);
                                            }
                                        } else {
                                            int keyCode2 = keyEvent.getKeyCode();
                                            if ((keyCode2 == 67 || keyCode2 == 112) && keyEvent.hasModifiers(4096)) {
                                                h6 = j0.h(cellLayout);
                                                launcher.removeItem(view, abstractC1584i1, true);
                                            } else {
                                                h6 = j0.h(cellLayout);
                                            }
                                        }
                                    }
                                    int o5 = j0.o(i6, indexOfChild, indexOfChild2, childCount, f3.z(view.getResources()), h6);
                                    boolean z5 = f3.z(view.getResources());
                                    View childAt3 = workspace.getChildAt(indexOfChild2);
                                    if (childAt3 instanceof CellLayout) {
                                        CellLayout cellLayout3 = (CellLayout) childAt3;
                                        switch (o5) {
                                            case -10:
                                            case -2:
                                                int i10 = indexOfChild2 - 1;
                                                if (o5 == -10) {
                                                    i10 = indexOfChild2 + 1;
                                                }
                                                int i11 = i10;
                                                if (view.getLayoutParams() instanceof L) {
                                                    i7 = ((L) view.getLayoutParams()).f17100b;
                                                } else {
                                                    i7 = 0;
                                                }
                                                V2 shortcutsAndWidgets2 = ((CellLayout) workspace.getChildAt(i11)).getShortcutsAndWidgets();
                                                if (shortcutsAndWidgets2 != null) {
                                                    ViewParent parent5 = shortcutsAndWidgets2.getParent();
                                                    if (parent5 instanceof CellLayout) {
                                                        CellLayout cellLayout4 = (CellLayout) parent5;
                                                        int[][] j6 = j0.j(cellLayout4, cellLayout4.getCountX(), i7);
                                                        i8 = i6;
                                                        int o6 = j0.o(i8, 100, i11, childCount, f3.z(view.getResources()), j6);
                                                        if (o6 == -8) {
                                                            childAt = B(workspace, cellLayout2, indexOfChild2, z5);
                                                            break;
                                                        } else if (o6 == -4) {
                                                            childAt = C(workspace, cellLayout2, indexOfChild2, z5);
                                                            break;
                                                        } else {
                                                            childAt = shortcutsAndWidgets2.getChildAt(o6);
                                                            break;
                                                        }
                                                    }
                                                }
                                                i8 = i6;
                                                childAt = null;
                                                break;
                                            case -9:
                                            case -5:
                                                int i12 = indexOfChild2 + 1;
                                                if (o5 == -5) {
                                                    i12 = indexOfChild2 - 1;
                                                }
                                                int i13 = i12;
                                                if (view.getLayoutParams() instanceof L) {
                                                    i9 = ((L) view.getLayoutParams()).f17100b;
                                                } else {
                                                    i9 = 0;
                                                }
                                                V2 shortcutsAndWidgets3 = ((CellLayout) workspace.getChildAt(i13)).getShortcutsAndWidgets();
                                                if (shortcutsAndWidgets3 != null) {
                                                    ViewParent parent6 = shortcutsAndWidgets3.getParent();
                                                    if (parent6 instanceof CellLayout) {
                                                        int o7 = j0.o(i6, 100, i13, childCount, f3.z(view.getResources()), j0.j((CellLayout) parent6, -1, i9));
                                                        if (o7 == -8) {
                                                            childAt = B(workspace, cellLayout2, indexOfChild2, z5);
                                                        } else if (o7 == -4) {
                                                            childAt = C(workspace, cellLayout2, indexOfChild2, z5);
                                                        } else {
                                                            childAt = shortcutsAndWidgets3.getChildAt(o7);
                                                        }
                                                    } else {
                                                        childAt = null;
                                                    }
                                                    i8 = i6;
                                                    break;
                                                }
                                                i8 = i6;
                                                childAt = null;
                                                break;
                                            case -8:
                                                childAt = B(workspace, cellLayout2, indexOfChild2, z5);
                                                i8 = i6;
                                                break;
                                            case -7:
                                                t5 = t(cellLayout3, z5);
                                                if (t5 == null) {
                                                    childAt = t(cellLayout2, z5);
                                                    i8 = i6;
                                                    break;
                                                }
                                                childAt = t5;
                                                i8 = i6;
                                            case -6:
                                                t5 = s(cellLayout3, z5);
                                                if (t5 == null) {
                                                    childAt = s(cellLayout2, z5);
                                                    i8 = i6;
                                                    break;
                                                }
                                                childAt = t5;
                                                i8 = i6;
                                            case -4:
                                                childAt = C(workspace, cellLayout2, indexOfChild2, z5);
                                                i8 = i6;
                                                break;
                                            case -3:
                                                int i14 = indexOfChild2 - 1;
                                                if (i14 >= 0 && i14 < workspace.getChildCount()) {
                                                    View childAt4 = workspace.getChildAt(i14);
                                                    if (childAt4 instanceof CellLayout) {
                                                        view2 = s((CellLayout) childAt4, z5);
                                                        if (view2 != null) {
                                                            childAt = s(cellLayout2, z5);
                                                            workspace.n0(i14);
                                                            i8 = i6;
                                                            break;
                                                        } else {
                                                            i8 = i6;
                                                            childAt = view2;
                                                            break;
                                                        }
                                                    }
                                                }
                                                view2 = null;
                                                if (view2 != null) {
                                                }
                                                break;
                                            default:
                                                if (shortcutsAndWidgets != null) {
                                                    if (o5 >= 0 && o5 < v22.getChildCount()) {
                                                        childAt = v22.getChildAt(o5);
                                                    } else if (v22.getChildCount() <= o5) {
                                                        if (o5 < shortcutsAndWidgets.getChildCount() + v22.getChildCount()) {
                                                            childAt = shortcutsAndWidgets.getChildAt(o5 - v22.getChildCount());
                                                        }
                                                    }
                                                    i8 = i6;
                                                    break;
                                                }
                                                i8 = i6;
                                                childAt = null;
                                                break;
                                        }
                                        if (childAt != null) {
                                            childAt.requestFocus();
                                            I(i8, view);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return D5;
    }

    public static View B(Workspace workspace, CellLayout cellLayout, int i6, boolean z5) {
        int i7 = i6 + 1;
        if (i7 >= workspace.getPageCount()) {
            return null;
        }
        View s4 = s((CellLayout) workspace.getChildAt(i7), z5);
        if (s4 == null) {
            View s5 = s(cellLayout, z5);
            workspace.n0(i7);
            return s5;
        }
        return s4;
    }

    public static View C(Workspace workspace, CellLayout cellLayout, int i6, boolean z5) {
        int i7 = i6 - 1;
        if (i7 < 0) {
            return null;
        }
        View t5 = t((CellLayout) workspace.getChildAt(i7), z5);
        if (t5 == null) {
            View t6 = t(cellLayout, z5);
            workspace.n0(i7);
            return t6;
        }
        return t5;
    }

    public static MappedByteBuffer D(Context context, Uri uri) {
        ParcelFileDescriptor openFileDescriptor;
        try {
            openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
        } catch (IOException unused) {
        }
        if (openFileDescriptor == null) {
            if (openFileDescriptor != null) {
                openFileDescriptor.close();
                return null;
            }
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                openFileDescriptor.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    public static void E(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
    }

    public static void I(int i6, View view) {
        if (i6 != 92) {
            if (i6 != 93) {
                if (i6 != 122) {
                    if (i6 != 123) {
                        switch (i6) {
                            case 19:
                                break;
                            case 20:
                                break;
                            case C0898l7.zzm /* 21 */:
                                view.playSoundEffect(1);
                                return;
                            case 22:
                                view.playSoundEffect(3);
                                return;
                            default:
                                return;
                        }
                    }
                }
            }
            view.playSoundEffect(4);
            return;
        }
        view.playSoundEffect(2);
    }

    public static final void J(int i6, int i7, Object[] objArr) {
        I4.d.e(objArr, "<this>");
        while (i6 < i7) {
            objArr[i6] = null;
            i6++;
        }
    }

    public static TypedValue K(Context context, int i6) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i6, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static int L(int i6, Context context, String str) {
        TypedValue K5 = K(context, i6);
        if (K5 != null) {
            return K5.data;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i6)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x008c, code lost:
    
        if (r1 == null) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized ClassLoader P() {
        ClassLoader classLoader;
        SecurityException e4;
        Thread thread;
        ThreadGroup threadGroup;
        C0227a c0227a;
        synchronized (e.class) {
            if (f21291a == null) {
                Thread thread2 = f21292b;
                ClassLoader classLoader2 = null;
                if (thread2 == null) {
                    ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                    if (threadGroup2 == null) {
                        thread2 = null;
                    } else {
                        synchronized (Void.class) {
                            try {
                                try {
                                    int activeGroupCount = threadGroup2.activeGroupCount();
                                    ThreadGroup[] threadGroupArr = new ThreadGroup[activeGroupCount];
                                    threadGroup2.enumerate(threadGroupArr);
                                    int i6 = 0;
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 < activeGroupCount) {
                                            threadGroup = threadGroupArr[i7];
                                            if ("dynamiteLoader".equals(threadGroup.getName())) {
                                                break;
                                            }
                                            i7++;
                                        } else {
                                            threadGroup = null;
                                            break;
                                        }
                                    }
                                    if (threadGroup == null) {
                                        threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                    }
                                    int activeCount = threadGroup.activeCount();
                                    Thread[] threadArr = new Thread[activeCount];
                                    threadGroup.enumerate(threadArr);
                                    while (true) {
                                        if (i6 < activeCount) {
                                            thread = threadArr[i6];
                                            if ("GmsDynamite".equals(thread.getName())) {
                                                break;
                                            }
                                            i6++;
                                        } else {
                                            thread = null;
                                            break;
                                        }
                                    }
                                    if (thread == null) {
                                        try {
                                            c0227a = new C0227a(threadGroup, "GmsDynamite");
                                        } catch (SecurityException e6) {
                                            e4 = e6;
                                        }
                                        try {
                                            c0227a.setContextClassLoader(null);
                                            c0227a.start();
                                            thread = c0227a;
                                        } catch (SecurityException e7) {
                                            e4 = e7;
                                            thread = c0227a;
                                            e4.getMessage();
                                            thread2 = thread;
                                            f21292b = thread2;
                                        }
                                    }
                                } catch (SecurityException e8) {
                                    e4 = e8;
                                    thread = null;
                                }
                            } finally {
                            }
                        }
                        thread2 = thread;
                    }
                    f21292b = thread2;
                }
                synchronized (thread2) {
                    try {
                        classLoader2 = f21292b.getContextClassLoader();
                    } catch (SecurityException e9) {
                        e9.getMessage();
                    }
                }
                f21291a = classLoader2;
            }
            classLoader = f21291a;
        }
        return classLoader;
    }

    public static final boolean a(Object[] objArr, int i6, int i7, List list) {
        if (i7 == list.size()) {
            for (int i8 = 0; i8 < i7; i8++) {
                if (I4.d.a(objArr[i6 + i8], list.get(i8))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final String b(Object[] objArr, int i6, int i7, AbstractC2207d abstractC2207d) {
        StringBuilder sb = new StringBuilder((i7 * 3) + 2);
        sb.append("[");
        for (int i8 = 0; i8 < i7; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i6 + i8];
            if (obj == abstractC2207d) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String sb2 = sb.toString();
        I4.d.d(sb2, "toString(...)");
        return sb2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [y4.c, java.lang.Object, N4.c] */
    public static final void c(View view) {
        I4.d.e(view, "<this>");
        ?? obj = new Object();
        W w5 = new W(view, obj);
        w5.f2225n = obj;
        obj.f2193n = w5;
        while (obj.hasNext()) {
            View view2 = (View) obj.next();
            T.a aVar = (T.a) view2.getTag(R.id.pooling_container_listener_holder_tag);
            if (aVar == null) {
                aVar = new T.a();
                view2.setTag(R.id.pooling_container_listener_holder_tag, aVar);
            }
            ArrayList arrayList = aVar.f3170a;
            int p02 = AbstractC2212i.p0(arrayList);
            if (-1 < p02) {
                throw AbstractC1854a.l(p02, arrayList);
            }
        }
    }

    public static void e(int i6, int i7, int i8) {
        if (i6 >= 0 && i7 <= i8) {
            if (i6 <= i7) {
            } else {
                throw new IllegalArgumentException(Up.i(i6, i7, "fromIndex: ", " > toIndex: "));
            }
        } else {
            StringBuilder r5 = Up.r("fromIndex: ", i6, ", toIndex: ", i7, ", size: ");
            r5.append(i8);
            throw new IndexOutOfBoundsException(r5.toString());
        }
    }

    public static final void f(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                com.bumptech.glide.d.a(th, th2);
            }
        }
    }

    public static void g(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] h(Serializable serializable) {
        if (serializable instanceof int[]) {
            int[] iArr = (int[]) serializable;
            long[] jArr = new long[iArr.length];
            for (int i6 = 0; i6 < iArr.length; i6++) {
                jArr[i6] = iArr[i6];
            }
            return jArr;
        }
        if (serializable instanceof long[]) {
            return (long[]) serializable;
        }
        return null;
    }

    public static boolean i(File file, Resources resources, int i6) {
        InputStream inputStream;
        try {
            inputStream = resources.openRawResource(i6);
            try {
                boolean j6 = j(file, inputStream);
                g(inputStream);
                return j6;
            } catch (Throwable th) {
                th = th;
                g(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    public static boolean j(File file, InputStream inputStream) {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    g(fileOutputStream);
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    return true;
                }
            }
        } catch (IOException e6) {
            e = e6;
            fileOutputStream2 = fileOutputStream;
            e.getMessage();
            g(fileOutputStream2);
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            g(fileOutputStream2);
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12, types: [X0.e, java.lang.Object] */
    public static j k(com.bumptech.glide.c cVar, List list, AppGlideModule appGlideModule) {
        k c1757f;
        k c1752a;
        int i6;
        Resources resources;
        String str;
        String str2;
        InterfaceC0151a interfaceC0151a = cVar.f6755k;
        com.bumptech.glide.g gVar = cVar.f6757m;
        Context applicationContext = gVar.getApplicationContext();
        I0.j jVar = gVar.f6787h;
        j jVar2 = new j();
        Object obj = new Object();
        C1708b c1708b = jVar2.g;
        synchronized (c1708b) {
            ((ArrayList) c1708b.f21053l).add(obj);
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 27) {
            jVar2.i(new Object());
        }
        Resources resources2 = applicationContext.getResources();
        ArrayList f6 = jVar2.f();
        C0156f c0156f = cVar.f6758n;
        C1856a c1856a = new C1856a(applicationContext, f6, interfaceC0151a, c0156f);
        C1751D c1751d = new C1751D(interfaceC0151a, new com.bumptech.glide.manager.d(12));
        p pVar = new p(jVar2.f(), resources2.getDisplayMetrics(), interfaceC0151a, c0156f);
        if (i7 >= 28 && ((Map) jVar.f1536l).containsKey(com.bumptech.glide.d.class)) {
            c1752a = new C1758g(1);
            c1757f = new C1758g(0);
        } else {
            c1757f = new C1757f(pVar, 0);
            c1752a = new C1752a(2, pVar, c0156f);
        }
        Class<InputStream> cls = InputStream.class;
        if (i7 >= 28) {
            i6 = i7;
            resources = resources2;
            jVar2.d("Animation", InputStream.class, Drawable.class, new C1822a(new g2.g(23, f6, c0156f), 1));
            jVar2.d("Animation", ByteBuffer.class, Drawable.class, new C1822a(new g2.g(23, f6, c0156f), 0));
        } else {
            i6 = i7;
            resources = resources2;
        }
        i1.d dVar = new i1.d(applicationContext);
        C1753b c1753b = new C1753b(c0156f);
        E1.h hVar = new E1.h(15, false);
        l1.c cVar2 = new l1.c(1);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        jVar2.a(ByteBuffer.class, new C1702B(5));
        jVar2.a(InputStream.class, new u(3, c0156f));
        jVar2.d("Bitmap", ByteBuffer.class, Bitmap.class, c1757f);
        jVar2.d("Bitmap", InputStream.class, Bitmap.class, c1752a);
        String str3 = Build.FINGERPRINT;
        Class<ParcelFileDescriptor> cls2 = ParcelFileDescriptor.class;
        if (!"robolectric".equals(str3)) {
            str = str3;
            str2 = "Animation";
            jVar2.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new C1757f(pVar, 1));
        } else {
            str = str3;
            str2 = "Animation";
        }
        jVar2.d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new C1751D(interfaceC0151a, new com.bumptech.glide.manager.e(10)));
        jVar2.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, c1751d);
        C1702B c1702b = C1702B.f21044l;
        jVar2.c(Bitmap.class, Bitmap.class, c1702b);
        jVar2.d("Bitmap", Bitmap.class, Bitmap.class, new C1748A(0));
        jVar2.b(Bitmap.class, c1753b);
        Resources resources3 = resources;
        jVar2.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C1752a(resources3, c1757f));
        jVar2.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C1752a(resources3, c1752a));
        jVar2.d("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C1752a(resources3, c1751d));
        jVar2.b(BitmapDrawable.class, new m2.h(interfaceC0151a, c1753b, 22, false));
        String str4 = str2;
        jVar2.d(str4, InputStream.class, C1857b.class, new C1863h(f6, c1856a, c0156f));
        jVar2.d(str4, ByteBuffer.class, C1857b.class, c1856a);
        jVar2.b(C1857b.class, new com.bumptech.glide.manager.e(16));
        jVar2.c(W0.d.class, W0.d.class, c1702b);
        jVar2.d("Bitmap", W0.d.class, Bitmap.class, new C1754c(interfaceC0151a));
        jVar2.d("legacy_append", Uri.class, Drawable.class, dVar);
        jVar2.d("legacy_append", Uri.class, Bitmap.class, new C1752a(1, dVar, interfaceC0151a));
        jVar2.j(new com.bumptech.glide.load.data.h(2));
        jVar2.c(File.class, ByteBuffer.class, new C1702B(6));
        jVar2.c(File.class, InputStream.class, new D.u(new C1702B(9)));
        jVar2.d("legacy_append", File.class, File.class, new C1748A(2));
        jVar2.c(File.class, ParcelFileDescriptor.class, new D.u(new C1702B(8)));
        jVar2.c(File.class, File.class, c1702b);
        jVar2.j(new m(c0156f));
        if (!"robolectric".equals(str)) {
            jVar2.j(new com.bumptech.glide.load.data.h(1));
        }
        K0.f fVar = new K0.f(applicationContext, 3);
        r rVar = new r(applicationContext, 1);
        androidx.emoji2.text.j jVar3 = new androidx.emoji2.text.j(applicationContext, 1);
        Class cls3 = Integer.TYPE;
        jVar2.c(cls3, InputStream.class, fVar);
        jVar2.c(Integer.class, InputStream.class, fVar);
        jVar2.c(cls3, AssetFileDescriptor.class, rVar);
        jVar2.c(Integer.class, AssetFileDescriptor.class, rVar);
        jVar2.c(cls3, Drawable.class, jVar3);
        jVar2.c(Integer.class, Drawable.class, jVar3);
        jVar2.c(Uri.class, InputStream.class, new androidx.emoji2.text.j(applicationContext, 2));
        jVar2.c(Uri.class, AssetFileDescriptor.class, new r(applicationContext, 3));
        u uVar = new u(2, resources3);
        androidx.media.j jVar4 = new androidx.media.j(6, resources3);
        z zVar = new z(resources3);
        jVar2.c(Integer.class, Uri.class, uVar);
        jVar2.c(cls3, Uri.class, uVar);
        jVar2.c(Integer.class, AssetFileDescriptor.class, jVar4);
        jVar2.c(cls3, AssetFileDescriptor.class, jVar4);
        jVar2.c(Integer.class, InputStream.class, zVar);
        jVar2.c(cls3, InputStream.class, zVar);
        jVar2.c(String.class, InputStream.class, new u(1));
        jVar2.c(Uri.class, InputStream.class, new u(1));
        jVar2.c(String.class, InputStream.class, new C1702B(13));
        jVar2.c(String.class, ParcelFileDescriptor.class, new C1702B(12));
        jVar2.c(String.class, AssetFileDescriptor.class, new C1702B(11));
        jVar2.c(Uri.class, InputStream.class, new C1708b(0, applicationContext.getAssets()));
        jVar2.c(Uri.class, AssetFileDescriptor.class, new androidx.media.j(5, applicationContext.getAssets()));
        int i8 = 4;
        jVar2.c(Uri.class, InputStream.class, new K0.f(applicationContext, i8));
        jVar2.c(Uri.class, InputStream.class, new r(applicationContext, i8));
        int i9 = i6;
        if (i9 >= 29) {
            jVar2.c(Uri.class, InputStream.class, new AbstractC0189f(applicationContext, cls));
            jVar2.c(Uri.class, ParcelFileDescriptor.class, new AbstractC0189f(applicationContext, cls2));
        }
        jVar2.c(Uri.class, InputStream.class, new u(4, contentResolver));
        jVar2.c(Uri.class, ParcelFileDescriptor.class, new C1708b(2, contentResolver));
        jVar2.c(Uri.class, AssetFileDescriptor.class, new androidx.media.j(7, contentResolver));
        jVar2.c(Uri.class, InputStream.class, new C1702B(14));
        jVar2.c(URL.class, InputStream.class, new com.bumptech.glide.manager.e(6));
        jVar2.c(Uri.class, File.class, new r(applicationContext, 2));
        jVar2.c(C1715i.class, InputStream.class, new C1708b(3));
        jVar2.c(byte[].class, ByteBuffer.class, new C1702B(2));
        jVar2.c(byte[].class, InputStream.class, new C1702B(4));
        jVar2.c(Uri.class, Uri.class, c1702b);
        jVar2.c(Drawable.class, Drawable.class, c1702b);
        jVar2.d("legacy_append", Drawable.class, Drawable.class, new C1748A(1));
        jVar2.k(Bitmap.class, BitmapDrawable.class, new z(resources3));
        jVar2.k(Bitmap.class, byte[].class, hVar);
        jVar2.k(Drawable.class, byte[].class, new g2.e(interfaceC0151a, hVar, cVar2, 26));
        jVar2.k(C1857b.class, byte[].class, cVar2);
        if (i9 >= 23) {
            C1751D c1751d2 = new C1751D(interfaceC0151a, new com.bumptech.glide.manager.d(11));
            jVar2.d("legacy_append", ByteBuffer.class, Bitmap.class, c1751d2);
            jVar2.d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new C1752a(resources3, c1751d2));
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            if (appGlideModule != null) {
                appGlideModule.registerComponents(applicationContext, cVar, jVar2);
            }
            return jVar2;
        }
        throw AbstractC1854a.m(it);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [O.Q, java.lang.Object] */
    public static boolean m(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int indexOfKey;
        WeakHashMap weakHashMap = S.f2213a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = Q.f2209d;
            Q q5 = (Q) view.getTag(R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            Q q6 = q5;
            if (q5 == null) {
                ?? obj = new Object();
                obj.f2210a = null;
                obj.f2211b = null;
                obj.f2212c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, obj);
                q6 = obj;
            }
            WeakReference weakReference2 = q6.f2212c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                q6.f2212c = new WeakReference(keyEvent);
                if (q6.f2211b == null) {
                    q6.f2211b = new SparseArray();
                }
                SparseArray sparseArray = q6.f2211b;
                if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
                    sparseArray.removeAt(indexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    throw AbstractC1854a.l(size, arrayList);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean n(InterfaceC0079l interfaceC0079l, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        Window window;
        boolean z5 = false;
        if (interfaceC0079l != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                return interfaceC0079l.h(keyEvent);
            }
            KeyEvent.DispatcherState dispatcherState = null;
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window2 = activity.getWindow();
                if (window2.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!f21293c) {
                            try {
                                f21294d = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            f21293c = true;
                        }
                        Method method = f21294d;
                        if (method != null) {
                            try {
                                Object invoke = method.invoke(actionBar, keyEvent);
                                if (invoke != null) {
                                    z5 = ((Boolean) invoke).booleanValue();
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                        if (z5) {
                            return true;
                        }
                    }
                }
                if (window2.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window2.getDecorView();
                if (S.c(decorView, keyEvent)) {
                    return true;
                }
                if (decorView != null) {
                    dispatcherState = decorView.getKeyDispatcherState();
                }
                return keyEvent.dispatch(activity, dispatcherState, activity);
            }
            if (callback instanceof Dialog) {
                Dialog dialog = (Dialog) callback;
                if (!e) {
                    try {
                        Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                        f21295f = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException unused3) {
                    }
                    e = true;
                }
                Field field = f21295f;
                if (field != null) {
                    try {
                        onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                    } catch (IllegalAccessException unused4) {
                    }
                    if (onKeyListener == null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                        return true;
                    }
                    window = dialog.getWindow();
                    if (!window.superDispatchKeyEvent(keyEvent)) {
                        return true;
                    }
                    View decorView2 = window.getDecorView();
                    if (S.c(decorView2, keyEvent)) {
                        return true;
                    }
                    if (decorView2 != null) {
                        dispatcherState = decorView2.getKeyDispatcherState();
                    }
                    return keyEvent.dispatch(dialog, dispatcherState, dialog);
                }
                onKeyListener = null;
                if (onKeyListener == null) {
                }
                window = dialog.getWindow();
                if (!window.superDispatchKeyEvent(keyEvent)) {
                }
            } else if ((view != null && S.c(view, keyEvent)) || interfaceC0079l.h(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    public static final void o(C2223c c2223c) {
        C2243c c2243c = new C2243c(10);
        Cursor A5 = c2223c.A("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (A5.moveToNext()) {
            try {
                c2243c.add(A5.getString(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    f(A5, th);
                    throw th2;
                }
            }
        }
        A5.close();
        ListIterator listIterator = android.support.v4.media.session.i.b(c2243c).listIterator(0);
        while (true) {
            C2241a c2241a = (C2241a) listIterator;
            if (c2241a.hasNext()) {
                String str = (String) c2241a.next();
                I4.d.d(str, "triggerName");
                if (str.startsWith("room_fts_content_sync_")) {
                    c2223c.l("DROP TRIGGER IF EXISTS ".concat(str));
                }
            } else {
                return;
            }
        }
    }

    public static final B4.b p(Enum[] enumArr) {
        I4.d.e(enumArr, "entries");
        return new B4.b(enumArr);
    }

    public static Drawable q(CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 23) {
            return D.c.c(compoundButton);
        }
        if (!f21296h) {
            try {
                Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f21296h = true;
        }
        Field field = g;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException unused2) {
                g = null;
            }
        }
        return null;
    }

    public static View s(CellLayout cellLayout, boolean z5) {
        int i6;
        int countX = cellLayout.getCountX();
        for (int i7 = 0; i7 < cellLayout.getCountY(); i7++) {
            if (z5) {
                i6 = -1;
            } else {
                i6 = 1;
            }
            int i8 = z5 ? countX - 1 : 0;
            while (i8 >= 0 && i8 < countX) {
                View e4 = cellLayout.f16637M.e(i8, i7);
                if (e4 != null && e4.isFocusable()) {
                    return e4;
                }
                i8 += i6;
            }
        }
        return null;
    }

    public static View t(CellLayout cellLayout, boolean z5) {
        int i6;
        int countX = cellLayout.getCountX();
        for (int countY = cellLayout.getCountY() - 1; countY >= 0; countY--) {
            if (z5) {
                i6 = 1;
            } else {
                i6 = -1;
            }
            int i7 = z5 ? 0 : countX - 1;
            while (i7 >= 0 && i7 < countX) {
                View e4 = cellLayout.f16637M.e(i7, countY);
                if (e4 != null && e4.isFocusable()) {
                    return e4;
                }
                i7 += i6;
            }
        }
        return null;
    }

    public static int u(ArrayList arrayList, InputStream inputStream, C0156f c0156f) {
        if (inputStream != null) {
            if (!inputStream.markSupported()) {
                inputStream = new w(inputStream, c0156f);
            }
            inputStream.mark(5242880);
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                try {
                    int d6 = ((X0.e) arrayList.get(i6)).d(inputStream, c0156f);
                    if (d6 != -1) {
                        return d6;
                    }
                } finally {
                    inputStream.reset();
                }
            }
        }
        return -1;
    }

    public static File w(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i6 = 0; i6 < 100; i6++) {
            File file = new File(cacheDir, str + i6);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public static String x(String str, String str2) {
        I4.d.e(str, "tableName");
        I4.d.e(str2, "triggerType");
        return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
    }

    public static ImageHeaderParser$ImageType y(ArrayList arrayList, InputStream inputStream, C0156f c0156f) {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new w(inputStream, c0156f);
        }
        inputStream.mark(5242880);
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                ImageHeaderParser$ImageType c6 = ((X0.e) arrayList.get(i6)).c(inputStream);
                inputStream.reset();
                if (c6 != ImageHeaderParser$ImageType.UNKNOWN) {
                    return c6;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static ImageHeaderParser$ImageType z(ArrayList arrayList, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                ImageHeaderParser$ImageType a6 = ((X0.e) arrayList.get(i6)).a(byteBuffer);
                AtomicReference atomicReference = s1.b.f23977a;
                if (a6 != ImageHeaderParser$ImageType.UNKNOWN) {
                    return a6;
                }
            } catch (Throwable th) {
                AtomicReference atomicReference2 = s1.b.f23977a;
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public abstract void F(Throwable th);

    public abstract void G(C1956d c1956d);

    public abstract Object H(int i6, Intent intent);

    public abstract void N();

    public abstract void O();

    public boolean d() {
        return false;
    }

    public abstract Intent l(Context context, Intent intent);

    public abstract void r(P2.u uVar, float f6, float f7);

    public androidx.media.j v(Context context, Intent intent) {
        return null;
    }

    public void M() {
    }
}

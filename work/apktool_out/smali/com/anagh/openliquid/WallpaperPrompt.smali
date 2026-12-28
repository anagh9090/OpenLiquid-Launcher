.class public final Lcom/anagh/openliquid/WallpaperPrompt;
.super Ljava/lang/Object;
.source "WallpaperPrompt"


# static fields
.field public static final synthetic M:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    return-void
.end method


.method public static final show(Landroid/app/Activity;)V
    .locals 6

    .line 1
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    const-string v1, "Use latest wallpaper?"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 8
    .line 9
    const-string v1, "Apply /wallpaper.jpg to your lock and home screen?"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 12
    .line 13
    new-instance v1, Lcom/anagh/openliquid/WallpaperPrompt$Yes;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/anagh/openliquid/WallpaperPrompt$Yes;-><init>(Landroid/app/Activity;)V

    .line 16
    .line 17
    const-string v2, "Yes"

    .line 18
    .line 19
    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 20
    .line 21
    new-instance v1, Lcom/anagh/openliquid/WallpaperPrompt$No;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/anagh/openliquid/WallpaperPrompt$No;-><init>(Landroid/app/Activity;)V

    .line 24
    .line 25
    const-string v2, "No"

    .line 26
    .line 27
    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 30
    .line 31
    move-result-object v0

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V

    .line 34
    .line 35
    .line 36
    return-void
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
.end method

.class public final Lcom/anagh/openliquid/WallpaperPrompt$Yes;
.super Ljava/lang/Object;
.implements Landroid/content/DialogInterface$OnClickListener;
.source "WallpaperPrompt.java"


# instance fields
.field final synthetic a:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/anagh/openliquid/WallpaperPrompt$Yes;->a:Landroid/app/Activity;

    .line 3
    return-void
.end method


.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/WallpaperPrompt$Yes;->a:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 4
    .line 5
    const-string v1, "wallpaper.jpg"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 8
    .line 9
    move-result-object v0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    .line 13
    invoke-static {v0, v1, v1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 14
    .line 15
    move-result-object v0

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    .line 21
    :cond_0
    .line 22
    iget-object v1, p0, Lcom/anagh/openliquid/WallpaperPrompt$Yes;->a:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-static {v1}, Landroid/app/WallpaperManager;->getInstance(Landroid/content/Context;)Landroid/app/WallpaperManager;

    .line 25
    .line 26
    move-result-object v1

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Landroid/app/WallpaperManager;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 29
    .line 30
    return-void
.end method

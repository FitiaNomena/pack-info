#!/bin/bash

APP_NAME="pack-info"
SRC_DIR="src/main/java"
WEB_DIR="src/main/webapp"
BUILD_DIR="build"
LIB_DIR="lib"
TOMCAT_WEBAPPS="/home/nomena/apache-tomcat-9.0.104/webapps"

# Nettoyage local
rm -rf $BUILD_DIR
mkdir -p $BUILD_DIR/WEB-INF/classes
mkdir -p $BUILD_DIR/WEB-INF/lib

# Nettoyage de l'ANCIEN déploiement sur Tomcat (dossier explosé + war)
# -> essentiel pour éviter de servir une version périmée
rm -rf "$TOMCAT_WEBAPPS/$APP_NAME"
rm -rf "$TOMCAT_WEBAPPS/PACK-INFO"
rm -f "$TOMCAT_WEBAPPS/$APP_NAME.war"
rm -f "$TOMCAT_WEBAPPS/PACK-INFO.war"

# 1. Copier le contenu web (web.xml, JSP, php/, assets, etc.)
cp -r $WEB_DIR/* $BUILD_DIR/

# 2. Copier les bibliothèques dans WEB-INF/lib
cp $LIB_DIR/*.jar $BUILD_DIR/WEB-INF/lib/

# 3. Récupérer les sources Java
find $SRC_DIR -name "*.java" > sources.txt

# 4. Compilation
javac -cp "$BUILD_DIR/WEB-INF/lib/*:$LIB_DIR/servlet-api.jar" -d $BUILD_DIR/WEB-INF/classes @sources.txt
rm sources.txt

# 5. Vérification que le php a bien été copié (sécurité)
if [ ! -f "$BUILD_DIR/php/ordiEtat.php" ]; then
    echo "ATTENTION : php/ordiEtat.php absent de $WEB_DIR — vérifiez le chemin source."
fi

# 6. Création de l'archive WAR
cd $BUILD_DIR || exit
jar -cvf "../$APP_NAME.war" .
cd ..

# 7. Déploiement vers Tomcat
cp -f $APP_NAME.war $TOMCAT_WEBAPPS/

echo ""
echo "Déploiement terminé sur /$APP_NAME. Redémarrez Tomcat si nécessaire."
echo ""
ICONEDITOR=/home/christian/git/iconeditor/
CLASSPATH=${CLASSPATH}:${ICONEDITOR}/lib/iconeditor.jar
CLASSPATH=${CLASSPATH}:${ICONEDITOR}/lib/image4j.jar
CLASSPATH=${CLASSPATH}:${ICONEDITOR}/lib/commons-math3-3.6.1.jar
cd ${ICONEDITOR}
echo $CLASSPATH
lpstat -p -d
# lpoptions -d EPSON_ET_2830_Series
# java -cp $CLASSPATH -Xmx4096M -Xms128M -XX:StartFlightRecording=filename=/home/christian/flight.jfr test.Main
java -cp $CLASSPATH -Xmx4096M -Xms128M test.Main
exit


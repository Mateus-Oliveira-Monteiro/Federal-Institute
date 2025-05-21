import 'package:flutter/material.dart';
const String Knumero_xp = '6000/10000';
const String Kquantidade_ouro = '2456';
const String Knome_user = 'Teteus';
const Color KcorContainer = Color.fromARGB(255, 0, 217, 255);
const Color KcorBorda = Color.fromARGB(62, 0, 0, 0);

BoxDecoration decoracaoBorda(corContainer) {
  return BoxDecoration(
    color: corContainer,
    borderRadius: BorderRadius.circular(5),
    border: Border.all(
      color: KcorBorda,
      width: 2,
    ),
  );
}

void main() {
  runApp(const MyApp());
}
class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      home: Scaffold(
        body: Column(
          children: [
            Row(
              mainAxisAlignment: MainAxisAlignment.spaceEvenly,
              children: [
                Expanded(
                  child: Container(
                    decoration: decoracaoBorda(KcorContainer),
                    height: 30,
                    margin: EdgeInsets.symmetric(horizontal: 8),
                    child: Center(
                      child: Text(
                        'XP',
                        style: TextStyle(fontSize: 24),
                      ),
                    ),
                  ),
                ),
                Expanded(
                  child: Container(
                    decoration: decoracaoBorda(Colors.yellow),
                    height: 30,
                    margin: EdgeInsets.symmetric(horizontal: 8),
                    child: Center(
                      child: Text(
                        'Ouro',
                        style: TextStyle(fontSize: 24),
                      ),
                    ),
                  ),
                ),
                Expanded(
                  child: Container(
                    decoration: decoracaoBorda(Colors.green),
                    height: 30,
                    margin: EdgeInsets.symmetric(horizontal: 8),
                    child: Center(
                      child: Text(
                        'Gema',
                        style: TextStyle(fontSize: 24),
                      ),
                    ),
                  ),
                ),
              ],
            ),
            Row(
              children: [
                Expanded(
                  child: Container(
                    height: 50,
                    margin: EdgeInsets.all(8),
                    decoration: decoracaoBorda(KcorContainer),
                    child: Row(
                      children: [
                        Icon(Icons.cell_tower, size: 50),
                        SizedBox(width: 8),
                        Expanded(
                          child: Row(
                            children: [
                              Text(
                                Knome_user,
                                style: TextStyle(fontSize: 24, color: Colors.white),
                              ),
                              Spacer(),
                              Container(
                                margin: EdgeInsets.only(right: 16),
                                child: Row(
                                  children: [
                                    Icon(Icons.takeout_dining_sharp, size: 40, color: Colors.yellow),
                                    SizedBox(width: 4),
                                    Text(
                                      Kquantidade_ouro,
                                      style: TextStyle(fontSize: 24, color: Colors.white),
                                    ),
                                  ],
                                ),
                              ),
                            ],
                          ),
                        ),
                      ],
                    ),
                  ),
                ),
                Container(
                  margin: EdgeInsets.only(right: 8),
                  height: 50,
                  width: 50,
                  decoration: decoracaoBorda(KcorContainer),
                  child: Center(
                    child: IconButton(
                      onPressed: () {
                        print("Settings");
                      },
                      icon: Icon(Icons.settings),
                      iconSize: 30,
                    ),
                  ),
                ),
              ],
            ),
            Row(
              mainAxisAlignment: MainAxisAlignment.spaceEvenly,
              children: [
                Expanded(
                  child: Container(
                    decoration: decoracaoBorda(KcorContainer),
                    height: 80,
                    margin: EdgeInsets.symmetric(horizontal: 8),
                    child: Center(
                      child: Text(
                        "Missões",
                        style: TextStyle(fontSize: 24),
                      ),
                    ),
                  ),
                ),
                Expanded(
                  child: Container(
                    decoration: decoracaoBorda(KcorContainer),
                    height: 80,
                    margin: EdgeInsets.symmetric(horizontal: 8),
                    child: Center(
                      child: Text(
                        'Baú da Coroa',
                        style: TextStyle(fontSize: 24),
                      ),
                    ),
                  ),
                ),
              ],
            )
          ],
        ),
      ),
    );
  }
}

import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'IFB Mobile Device Admin',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(
        primarySwatch: Colors.green,
        useMaterial3: true,
      ),
      home: const HomeScreen(),
    );
  }
}

class HomeScreen extends StatefulWidget {
  const HomeScreen({super.key});

  @override
  State<HomeScreen> createState() => _HomeScreenState();
}

class _HomeScreenState extends State<HomeScreen> {
  static const plataformaNativa = MethodChannel('br.edu.ifb/seguranca');

  // Função direta que manda o comando para o Android
  Future<void> _executeWipeImediato() async {
    try {
      await plataformaNativa.invokeMethod('dispararWipeNativo');
    } on PlatformException catch (e) {
      ScaffoldMessenger.of(context).showSnackBar(
        SnackBar(
          content: Text("Erro do Sistema: ${e.message}"),
          backgroundColor: Colors.red,
        ),
      );
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('IFB - Destruição Imediata', style: TextStyle(color: Colors.white)),
        backgroundColor: const Color(0xFF006633),
        centerTitle: true,
      ),
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          crossAxisAlignment: CrossAxisAlignment.stretch,
          children: [
            Card(
              color: Colors.green[100],
              shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(12)),
              child: const Padding(
                padding: EdgeInsets.all(20.0),
                child: Column(
                  children: [
                    Icon(Icons.shield, size: 64, color: Color(0xFF006633)),
                    SizedBox(height: 10),
                    Text(
                      "Ambiente Pronto para Testes\nCertifique-se de que o app está ativo em: Configurações -> Apps de Admin.",
                      textAlign: TextAlign.center,
                      style: TextStyle(fontSize: 15, fontWeight: FontWeight.bold, color: Color(0xFF003311)),
                    ),
                  ],
                ),
              ),
            ),
            const SizedBox(height: 50),
            // BOTÃO VERMELHO: Totalmente destravado e funcional
            ElevatedButton.icon(
              style: ElevatedButton.styleFrom(
                padding: const EdgeInsets.symmetric(vertical: 20),
                backgroundColor: Colors.red[700],
                foregroundColor: Colors.white,
                elevation: 5,
              ),
              onPressed: _executeWipeImediato, // Chama a função nativa direto!
              icon: const Icon(Icons.delete_forever, size: 28),
              label: const Text(
                "FORÇAR WIPE AGORA (Botão 2)",
                style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold),
              ),
            ),
          ],
        ),
      ),
    );
  }
}
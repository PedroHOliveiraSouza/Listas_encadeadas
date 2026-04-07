package ed01;

public class Listaencadeada {
	private No primeiroelemento;
	private No ultimoelemento;

	public void adicionarelemento(String elemento) {
		if (primeiroelemento == null && ultimoelemento == null) {
			No n = new No(elemento);
			primeiroelemento = n;
			ultimoelemento = n;
		} else {
			No n = new No(elemento);
			ultimoelemento.proximo = n;
			ultimoelemento = n;
		}

	}

	public void listartodos() {
		No item = primeiroelemento;
		while (item != null) {
			System.out.println(item.elemento);
			item = item.proximo;
		}
	}

	public String buscarelemento(String elemento) {
		String retorno = null;
		No item = primeiroelemento;

		while (item != null) {
			if (elemento.equalsIgnoreCase(item.elemento)) {
				retorno = item.elemento;
				break;
			}
			item = item.proximo;
		}

		return retorno;
	}

	public boolean excluirelemento(String elemento) {
		No item = primeiroelemento;
		No itemaux = primeiroelemento;

		while (item != null) {
			if (elemento.equalsIgnoreCase(item.elemento)) {
				if (primeiroelemento == item) {
					if (item.proximo != null) {
						primeiroelemento = primeiroelemento.proximo;
					} else {
						primeiroelemento = null;
						ultimoelemento = null;
					}
				} else {
					if (ultimoelemento == item) {
						ultimoelemento = itemaux;
						itemaux.proximo = null;
					} else {
						itemaux.proximo = item.proximo;
					}
				}
				return true;
			}
			itemaux = item;
			item = item.proximo;
		}

		return false;
	}
}
